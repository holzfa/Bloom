/*
package builtin

import AnalyzerModuleBase
import builtin.nodes.DeclarationView
import MessageBag
import builtin.nodes.ExtensionNameData
import builtin.nodes.IdentifierPath
import builtin.nodes.OperatorNameData
import builtin.nodes.declarations.FunctionData
import builtin.nodes.declarations.InstanceData
import builtin.nodes.declarations.ModuleData
import builtin.nodes.declarations.PropertyData
import builtin.nodes.declarations.VariableData
import kotlin.collections.forEach

class SymbolTableBuilder(bag: MessageBag): AnalyzerModuleBase(bag) {
    fun build(declarations: List<DeclarationView>): ModuleTable {
        val mMap = ModuleTable()

        declarations.filterIsInstance<ModuleData>().forEach {
            mMap.add(it.path, buildTable(it.declarations))
        }

        val globals = buildTable(declarations.filter{ it !is ModuleData })
        if (!globals.isEmpty) mMap.add(IdentifierPath.empty, globals)

        return mMap
    }

    private fun buildTable(
        declarations: List<DeclarationView>
    ): SymbolTable {
        val table = SymbolTable()

        declarations.forEach {
            when (it) {
                is InstanceData -> {
                    table.instances.add(InstanceSymbol(
                        if (it.declarations != null) buildTable(it.declarations!!)
                        else null,
                        it
                    ))
                }
                is VariableData -> {
                    table.values.add(it)
                }

                is PropertyData -> {
                    if (it.name !is ExtensionNameData) table.values.add(it)
                    else table.extensions.add(it)
                }
                is FunctionData -> {
                    if (it.name is ExtensionNameData) table.extensions.add(it)
                    else if (it.name is OperatorNameData) table.operators.add(it)
                    else table.functions.add(it)
                }
            }
        }

        return table
    }
}*/
