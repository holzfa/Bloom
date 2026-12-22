package io.holzfa.bloom.codegen

import AstView
import AstVisitor
import DeclarationView
import FileView
import io.holzfa.bloom.messages.MessageBag
import io.holzfa.bloom.messages.MessageCollector
import io.holzfa.bloom.llvm.ModuleBuilder
import io.holzfa.bloom.TextRange
import TypeView
import builtin.nodes.declarations.FunctionView
import builtin.nodes.declarations.InstanceView
import builtin.nodes.declarations.ModuleView
import io.holzfa.bloom.analyser.builtin.ModuleTable
import io.holzfa.bloom.entityTree.EntityTree
import io.holzfa.bloom.llvm.types.I32Type
import io.holzfa.bloom.llvm.types.Type
import io.holzfa.bloom.llvm.types.VoidType
import kotlin.collections.orEmpty

class CodeGenerator(bag: MessageBag = MessageBag.bin): AstVisitor<Unit, String>("Code Generator", bag) {
    val module = ModuleBuilder()
    var names: NameTable = NameTable()

    override fun init() {
        names = GlobalNameGenerator().walk(tree)

        register<FileView> { it.declarations.forEach(::visit) }
        register<ModuleView> { it.declarations.forEach(::visit) }
        register<InstanceView<*>> { it.declarations?.forEach(::visit)  }
        register<FunctionView> {
            module.createFunction(names[it.id] ?: "<ungenerated>", type(it.returnType), it.parameters?.map { p -> type(p.type) }.orEmpty())
        }
    }

    fun type(type: TypeView<*>?): Type {
        return if (type != null) I32Type else VoidType
    }


    override fun convertReturn(value: Unit): String = module.irCode

    override fun handleDefault(node: AstView<*>) { }
}