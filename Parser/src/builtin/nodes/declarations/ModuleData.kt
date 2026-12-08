package builtin.nodes.declarations

import builtin.nodes.DeclarationView
import TextRange
import builtin.nodes.DeclarationData
import builtin.nodes.IdentifierPath
import builtin.nodes.ImplementationData
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree

data class ModuleData(
    val path: IdentifierPath,
    val declarations: EntityList,
    override val pos: TextRange
): DeclarationData
class ModuleView(override val id: EntityId, override val tree: EntityTree): DeclarationView<ModuleData> {
    val path get() = data.path
    val declarations get() = data.declarations.map { tree[it] as ImplementationData }
}
