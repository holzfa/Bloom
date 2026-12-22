package io.holzfa.bloom.parser.builtin.builtin.nodes.declarations

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.DeclarationData
import io.holzfa.bloom.parser.builtin.DeclarationView
import io.holzfa.bloom.parser.builtin.TypeView
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityList
import io.holzfa.bloom.entityTree.EntityTree
import io.holzfa.bloom.parser.builtin.builtin.nodes.BlockView
import io.holzfa.bloom.parser.builtin.builtin.nodes.ComplexNameView
import io.holzfa.bloom.parser.builtin.builtin.nodes.GenericView
import io.holzfa.bloom.parser.builtin.builtin.nodes.Modifier
import io.holzfa.bloom.parser.builtin.builtin.nodes.ParameterView


data class FunctionData(
    val modifiers: Set<Modifier>,
    val name: EntityId?,
    val generics: EntityList?,
    val parameters: EntityList?,
    val returnType: EntityId?,
    val body: EntityId?,
    override val pos: TextRange
): DeclarationData {
    override fun view(id: EntityId, tree: EntityTree) = FunctionView(id, tree)
}
class FunctionView(id: EntityId, tree: EntityTree): DeclarationView<FunctionData>(id, tree) {
    val modifiers get() = data.modifiers
    val name get() = data.name?.let { tree.view<ComplexNameView<*>>(it) }
    val generics get() = data.generics?.map { tree.view<GenericView>(it) }
    val parameters get() = data.parameters?.map { tree.view<ParameterView>(it) }
    val returnType get() = data.returnType?.let { tree.view<TypeView<*>>(it) }
    val body get() = data.body?.let { tree.view<BlockView>(it) }
}
