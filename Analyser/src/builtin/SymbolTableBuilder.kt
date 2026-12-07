package builtin

import DeclarationNode
import MessageBag
import MessageCollector
import TextRange
import builtin.nodes.ExtensionName
import builtin.nodes.IdentifierPath
import builtin.nodes.OperatorName
import builtin.nodes.declarations.ClassDeclaration
import builtin.nodes.declarations.EnumDeclaration
import builtin.nodes.declarations.FunctionDeclaration
import builtin.nodes.declarations.InstanceNode
import builtin.nodes.declarations.ModuleDeclaration
import builtin.nodes.declarations.ObjectDeclaration
import builtin.nodes.declarations.PropertyDeclaration
import builtin.nodes.declarations.StructDeclaration
import builtin.nodes.declarations.TraitDeclaration
import builtin.nodes.declarations.VariableDeclaration
import kotlin.collections.forEach

class SymbolTableBuilder(bag: MessageBag): MessageCollector<TextRange>(bag, "") {
    fun build(declarations: List<DeclarationNode>): ModuleTable {
        val mMap = ModuleTable()

        declarations.filterIsInstance<ModuleDeclaration>().forEach {
            mMap.add(it.path, buildTable(it.declarations))
        }

        val globals = buildTable(declarations.filter{ it !is ModuleDeclaration })
        if (!globals.isEmpty) mMap.add(IdentifierPath.empty, globals)

        return mMap
    }

    private fun buildTable(
        declarations: List<DeclarationNode>
    ): SymbolTable {
        val table = SymbolTable()

        declarations.forEach {
            when (it) {
                is InstanceNode -> {
                    table.instances.add(InstanceSymbol(
                        if (it.declarations != null) buildTable(it.declarations!!)
                        else null,
                        it
                    ))
                }
                is VariableDeclaration -> {
                    table.values.add(it)
                }

                is PropertyDeclaration -> {
                    if (it.name !is ExtensionName) table.values.add(it)
                    else table.extensions.add(it)
                }
                is FunctionDeclaration -> {
                    if (it.name is ExtensionName) table.extensions.add(it)
                    else if (it.name is OperatorName) table.operators.add(it)
                    else table.functions.add(it)
                }
            }
        }

        return table
    }
}