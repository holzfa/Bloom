package io.holzfa.bloom.parser.builtin.builtin.nodes.declarations

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityList
import io.holzfa.bloom.entityTree.EntityTree
import io.holzfa.bloom.parser.builtin.builtin.nodes.GenericView
import io.holzfa.bloom.parser.builtin.builtin.nodes.ImplementationView
import io.holzfa.bloom.parser.builtin.builtin.nodes.Modifier
import io.holzfa.bloom.parser.builtin.builtin.nodes.ParameterView


data class ClassData(
    val modifiers: Set<Modifier>,
    override val name: String,
    val generics: EntityList?,
    val parameters: EntityList?,
    val bases: EntityList?,
    override val declarations: EntityList?,
    override val pos: TextRange
): InstanceData{
    override fun view(id: EntityId, tree: EntityTree) = ClassView(id, tree)
}
class ClassView(id: EntityId, tree: EntityTree): InstanceView<ClassData>(id, tree) {
    val modifiers get() = data.modifiers
    val generics get() = data.generics?.map { tree.view<GenericView>(it) }
    val parameters get() = data.parameters?.map { tree.view<ParameterView>(it) }
    val bases get() = data.bases?.map { tree.view<ImplementationView>(it) }
}
