package builtin.nodes.declarations

import builtin.nodes.DeclarationView
import TextRange
import builtin.nodes.DeclarationData
import builtin.nodes.TypeData
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree

data class ExtensionsData(
    val targetType: EntityId,
    val declarations: EntityList?,
    override val pos: TextRange
): DeclarationData
class ExtensionsView(override val id: EntityId, override val tree: EntityTree): DeclarationView<ExtensionsData> {
    val targetType get() = tree[data.targetType] as TypeData
    val declarations get() = data.declarations?.map { tree[it] as DeclarationData }
}