package builtin

import AstNode
import AstVisitor
import DeclarationNode
import TypeNode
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
    val typeStack: Stack<TypeNode> = Stack()
    val containingType: TypeNode get() = typeStack.peek()

    constructor() {
        register(this::symbolizeFunction)
        register<ModuleDeclaration> {
            it.declarations.forEach(this::visit)
            modulePath = it.path
            null
        }
        register<ClassDeclaration> {
            it.declarations?.forEach(this::visit)
            null
        }
        register<StructDeclaration> {
            it.declarations?.forEach(this::visit)
            null
        }
        register<TraitDeclaration> {
            it.declarations?.forEach(this::visit)
            null
        }
        register<ObjectDeclaration> {
            it.declarations?.forEach(this::visit)
            null
        }
        register<EnumDeclaration> {
            it.declarations?.forEach(this::visit)
            null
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
        if (function.name is ExtensionName) {
            val extName = (function.name as ExtensionName)
            if (extName.extension is ScalarName) {
                val name = (extName.extension as ScalarName).text
                return FunctionSymbol(
                    name = name,
                    generics = function.generics ?: emptyList(),
                    parameters = function.parameters ?: emptyList(),
                    returnType = function.returnType,
                    path = modulePath
                )
            } else return symbolizeOperator(function)
        } else {
            return FunctionSymbol(
                name = (function.name as ScalarName).text,
                generics = function.generics ?: emptyList(),
                parameters = function.parameters ?: emptyList(),
                returnType = function.returnType,
                path = modulePath
            )
        }
    }

    fun symbolizeOperator(function: FunctionDeclaration): OperatorSymbol? {
        val getSymbol: (OperatorName) -> OperatorSymbol? = {
            if (function.parameters?.count() == 1) {
                BinarySymbol(
                    originalType = containingType,
                    otherType = function.parameters!![0].type,
                    operator = it.op,
                    path = modulePath
                )
            } else if (function.parameters?.count() == 0) {
                UnarySymbol(
                    type = containingType,
                    operator = it.op,
                    path = modulePath
                )
            } else null
        }

        if (function.name is ExtensionName) {
            val extName = (function.name as ExtensionName)
            if (extName.extension is OperatorName) {
                val name = (extName.extension as OperatorName)
                return getSymbol(name)
            } else return null
        } else {
            if (function.name is OperatorName) {
                val name = (function.name as OperatorName)
                return getSymbol(name)
            } else return null
        }
    }

    override fun handleDefault(node: AstNode): Symbol? = null
}