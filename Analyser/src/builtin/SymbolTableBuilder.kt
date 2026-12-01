package builtin

import AstNode
import AstVisitor
import DeclarationNode
import MessageBag
import builtin.nodes.ExtensionName
import builtin.nodes.IdentifierPath
import builtin.nodes.OperatorName
import builtin.nodes.ScalarName
import builtin.nodes.declarations.ClassDeclaration
import builtin.nodes.declarations.EnumDeclaration
import builtin.nodes.declarations.FunctionDeclaration
import builtin.nodes.declarations.ModuleDeclaration
import builtin.nodes.declarations.ObjectDeclaration
import builtin.nodes.declarations.StructDeclaration
import builtin.nodes.declarations.TraitDeclaration
import builtin.symbols.BinarySymbol
import builtin.symbols.ClassSymbol
import builtin.symbols.ExtensionSymbol
import builtin.symbols.FunctionSymbol
import builtin.symbols.InstanceSymbol
import builtin.symbols.OperatorSymbol
import builtin.symbols.ValueSymbol
import builtin.symbols.Symbol
import builtin.symbols.SymbolTable
import builtin.symbols.UnarySymbol
import java.util.Stack
import kotlin.collections.forEach

class SymbolTableBuilder: AstVisitor<Symbol?> {
    var modulePath: IdentifierPath = IdentifierPath.empty
    val symbolStack: Stack<InstanceSymbol> = Stack()
    val containingInstance: InstanceSymbol? get() = symbolStack.peek()


    constructor(bag: MessageBag) : super(bag) {
        register(this::symbolizeFunction)
        register<ModuleDeclaration> {
            it.declarations.forEach(this::visit)
            modulePath = it.path
            null
        }
        register<ClassDeclaration> {
            val symbol = symbolizeClass()
            symbolStack.push(symbol)

            symbol
        }
        register<StructDeclaration> {
            val symbol = symbolizeStruct()
            symbolStack.push(symbol)

            symbol
        }
        register<TraitDeclaration> {
            val symbol = symbolizeTrait()
            symbolStack.push(symbol)

            symbol
        }
        register<ObjectDeclaration> {
            val symbol = symbolizeObject()
            symbolStack.push(symbol)

            symbol
        }
        register<EnumDeclaration> {
            val symbol = symbolizeEnum()
            symbolStack.push(symbol)

            symbol
        }
    }

    fun build(declarations: List<DeclarationNode>): SymbolTable {
        val table = SymbolTable()

        val symbols = declarations.mapNotNull { visit(it) }
        table.instances.addAll(symbols.filterIsInstance<InstanceSymbol>())
        table.functions.addAll(symbols.filterIsInstance<FunctionSymbol>())
        table.operators.addAll(symbols.filterIsInstance<OperatorSymbol>())
        table.values.addAll(symbols.filterIsInstance<ValueSymbol>())
        table.extensions.addAll(symbols.filterIsInstance<ExtensionSymbol>())

        return table
    }

    fun symbolizeFunction(function: FunctionDeclaration): Symbol? {
        when (function.name) {
            is ExtensionName -> {
                val extName = (function.name as ExtensionName)
                val symbol = if (extName.extension is ScalarName) {
                    val name = (extName.extension as ScalarName).text
                    FunctionSymbol(
                        name = name,
                        generics = function.generics ?: emptyList(),
                        parameters = function.parameters ?: emptyList(),
                        returnType = function.returnType,
                        node = function,
                        path = modulePath
                    )
                } else symbolizeOperator(function)

                // Early return if the operator function turned out to be null
                if (symbol == null) return symbol

                return ExtensionSymbol(
                    targetType = extName.type,
                    symbol = symbol,
                    path = modulePath
                )
            }

            is ScalarName -> {
                return FunctionSymbol(
                    name = (function.name as ScalarName).text,
                    generics = function.generics ?: emptyList(),
                    parameters = function.parameters ?: emptyList(),
                    returnType = function.returnType,
                    node = function,
                    path = modulePath
                )
            }

            else -> return symbolizeOperator(function)
        }
    }

    fun symbolizeOperator(function: FunctionDeclaration): OperatorSymbol? {
        if (function.name is ExtensionName) {
            val extName = (function.name as ExtensionName)
            if (extName.extension is OperatorName) {
                val name = (extName.extension as OperatorName)
                val symbol = if (function.parameters?.count() == 1) {
                    BinarySymbol(
                        parentInstance = containingInstance ?: return null,
                        otherType = function.parameters!![0].type,
                        operator = name.op,
                        node = function,
                        path = modulePath
                    )
                } else if (function.parameters?.count() == 0) {
                    UnarySymbol(
                        parentInstance = containingInstance ?: return null,
                        operator = name.op,
                        node = function,
                        path = modulePath
                    )
                } else null

                return symbol
            }
        } else {
            if (function.name is OperatorName) {
                val name = (function.name as OperatorName)
                val symbol = if (function.parameters?.count() == 1) {
                    BinarySymbol(
                        parentInstance = containingInstance ?: return null,
                        otherType = function.parameters!![0].type,
                        operator = name.op,
                        node = function,
                        path = modulePath
                    )
                } else if (function.parameters?.count() == 0) {
                    UnarySymbol(
                        parentInstance = containingInstance ?: return null,
                        operator = name.op,
                        node = function,
                        path = modulePath
                    )
                } else return null

                return symbol
            }
        }

        return null
    }

    fun symbolizeClass(): ClassSymbol? {

    }

    override fun handleDefault(node: AstNode): Symbol? = null
}