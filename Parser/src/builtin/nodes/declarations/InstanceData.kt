package builtin.nodes.declarations

import builtin.nodes.AstData
import builtin.nodes.AstView
import builtin.nodes.DeclarationData
import builtin.nodes.DeclarationView
import entityTree.EntityList

interface InstanceData: DeclarationData {
    val declarations: EntityList?
}
interface InstanceView<TData: InstanceData>: DeclarationView<TData> {
    val declarations get() = data.declarations?.map { tree[id] as DeclarationData }
}