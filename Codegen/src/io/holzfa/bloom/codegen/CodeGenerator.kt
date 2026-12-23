package io.holzfa.bloom.codegen

import io.holzfa.bloom.parser.builtin.AstView
import io.holzfa.bloom.parser.builtin.AstVisitor
import io.holzfa.bloom.parser.builtin.FileView
import io.holzfa.bloom.messages.MessageBag
import io.holzfa.bloom.llvm.ModuleBuilder
import io.holzfa.bloom.parser.builtin.TypeView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.FunctionView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.InstanceView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.ModuleView
import io.holzfa.bloom.llvm.types.I32Type
import io.holzfa.bloom.llvm.types.Type
import io.holzfa.bloom.llvm.types.VoidType
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.StructView
import kotlin.collections.orEmpty

class CodeGenerator(bag: MessageBag = MessageBag.bin): AstVisitor<Unit, String>("Code Generator", bag) {
    val module = ModuleBuilder()
    var names: NameTable = NameTable()

    override fun init() {
        names = GlobalNameGenerator().walk(tree)

        register<FileView> { it.declarations.forEach(::visit) }
        register<ModuleView> { it.declarations.forEach(::visit) }
        register<InstanceView<*>> {
            it.declarations?.forEach(::visit)
        }

        register<FunctionView> {
            module.createFunction(names[it.id] ?: "<un-generated>", type(it.returnType), it.parameters?.map { p -> type(p.type) }.orEmpty())
        }
    }

    fun type(type: TypeView<*>?): Type {
        return if (type != null) I32Type else VoidType
    }


    override fun convertReturn(value: Unit): String = module.irCode

    override fun handleDefault(node: AstView<*>) { }
}