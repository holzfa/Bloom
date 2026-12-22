package io.holzfa.bloom.codegen

import AstView
import AstVisitor
import FileView
import builtin.nodes.ComplexNameView
import builtin.nodes.ExtensionNameView
import builtin.nodes.IdentifierPath
import builtin.nodes.OperatorNameView
import builtin.nodes.ScalarNameView
import builtin.nodes.declarations.FunctionView
import builtin.nodes.declarations.InstanceView
import builtin.nodes.declarations.ModuleView
import builtin.nodes.declarations.VariableDeclarationView
import io.holzfa.bloom.notNull
import java.util.Stack
import kotlin.collections.forEach

class GlobalNameGenerator: AstVisitor<Unit, NameTable>("Name Generator") {
    var module: IdentifierPath = IdentifierPath.empty
    var instancePath: Stack<String> = Stack()
    val table = NameTable()


    init {
        register<FileView> { it.declarations.forEach(this::visit); table }
        register<ModuleView> {
            module = it.path
            it.declarations.forEach(this::visit)
            table
        }
        register<InstanceView<*>> { instancePath.push(it.name); it.declarations?.forEach(this::visit); instancePath.pop(); table }

        register<FunctionView> { it.name.notNull { n -> table.add(it.id, name(n)) } ?: table }

        register<VariableDeclarationView> { table.add(it.id, name(it.name)) }
    }

    
    fun name (symbol: ComplexNameView<*>): String = when (symbol) {
        is ScalarNameView -> name(symbol.text)
        is OperatorNameView -> name(symbol.op.toString())
        is ExtensionNameView -> symbol.extension.notNull { name(it) } ?: "<ext-error>"
        else -> "<error>"
    }

    fun name(symbol: String): String {
        val path = instancePath.joinToString(separator = ".")

        return if (path.isNotEmpty()) {
            "${module}-${path}-${symbol}"
        } else "${module}-${symbol}"
    }

    override fun convertReturn(value: Unit): NameTable = table

    override fun handleDefault(node: AstView<*>) {  }
}