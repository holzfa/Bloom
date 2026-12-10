package builtin.nodes.declarations

import DeclarationData
import DeclarationView
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree


interface InstanceData: DeclarationData {
    val declarations: EntityList?
}
abstract class InstanceView<TData: InstanceData>(id: EntityId, tree: EntityTree): DeclarationView<TData>(id, tree) {
    val declarations get() = data.declarations?.map { tree.view<DeclarationView<*>>(it) }
}
