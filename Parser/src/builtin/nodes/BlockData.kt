package builtin.nodes

import TextRange
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree

data class BlockData(
    val statementIds: EntityList,
    override val pos: TextRange
): AstData
class BlockView(override val id: EntityId, override val tree: EntityTree): AstView<BlockData> {
    override val data: BlockData
        get() = tree[id] as BlockData

    val statements get() = data.statementIds.map { tree[id] as StatementData }
}