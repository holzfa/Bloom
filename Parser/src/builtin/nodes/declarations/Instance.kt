package builtin.nodes.declarations

import builtin.nodes.AstData
import builtin.nodes.AstView
import builtin.nodes.DeclarationData
import builtin.nodes.DeclarationView
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree
import entityTree.view

interface InstanceData: DeclarationData {
    val declarations: EntityList?
}
abstract class InstanceView<TData: InstanceData>(id: EntityId, tree: EntityTree): DeclarationView<TData>(id, tree) {
    val declarations get() = data.declarations?.map { tree.view<DeclarationView<*>>(it) }
}
