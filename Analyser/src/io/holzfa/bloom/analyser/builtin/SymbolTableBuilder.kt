package io.holzfa.bloom.analyser.builtin

import io.holzfa.bloom.analyser.AnalyzerModuleBase
import DeclarationView
import FileView
import io.holzfa.bloom.messages.MessageBag
import builtin.nodes.ExtensionNameView
import builtin.nodes.IdentifierPath
import builtin.nodes.OperatorNameView
import builtin.nodes.declarations.ExtensionsView
import builtin.nodes.declarations.FunctionView
import builtin.nodes.declarations.InstanceView
import builtin.nodes.declarations.ModuleView
import builtin.nodes.declarations.PropertyView
import builtin.nodes.declarations.VariableDeclarationView
import io.holzfa.bloom.entityTree.EntityTree
import kotlin.collections.filter
import kotlin.collections.forEach

class SymbolTableBuilder(bag: MessageBag): AnalyzerModuleBase(bag, "Symbol Table Builder") {
    fun build(tree: EntityTree): ModuleTable {
        val mMap = ModuleTable()
        val declarations = (tree.root as FileView).declarations

        val globals = buildTable(declarations.filter { it !is ModuleView })
        if (!globals.isEmpty) mMap.add(IdentifierPath.empty, globals)

        declarations.filterIsInstance<ModuleView>().forEach {
            mMap.add(it.path, buildTable(it.declarations))
        }

        return mMap
    }

    private fun buildTable(
        declarations: List<DeclarationView<*>>
    ): SymbolTable {
        val table = SymbolTable()

        declarations.forEach {
            when (it) {
                is InstanceView -> {
                    table.instances.add(InstanceSymbol(
                        if (it.declarations != null) buildTable(it.declarations!!)
                        else null,
                        it
                    ))
                }
                is VariableDeclarationView -> {
                    table.values.add(it)
                }

                is PropertyView -> {
                    if (it.name !is ExtensionNameView) table.values.add(it)
                    else table.extensions.add(it)
                }

                is FunctionView -> {
                    if (it.name is ExtensionNameView) table.extensions.add(it)
                    else if (it.name is OperatorNameView) table.operators.add(it)
                    else table.functions.add(it)
                }

                is ExtensionsView -> {
                    if (it.declarations != null) table.extensions.addAll(it.declarations!!)
                }
            }
        }

        return table
    }
}
