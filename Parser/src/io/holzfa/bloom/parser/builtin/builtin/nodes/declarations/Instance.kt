package io.holzfa.bloom.parser.builtin.builtin.nodes.declarations

import io.holzfa.bloom.parser.builtin.DeclarationData
import io.holzfa.bloom.parser.builtin.DeclarationView
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityList
import io.holzfa.bloom.entityTree.EntityTree


interface InstanceData: DeclarationData {
    val declarations: EntityList?
    val name: String
}
abstract class InstanceView<TData: InstanceData>(id: EntityId, tree: EntityTree): DeclarationView<TData>(id, tree) {
    val declarations get() = data.declarations?.map { tree.view<DeclarationView<*>>(it) }
    val name get() = data.name
}
