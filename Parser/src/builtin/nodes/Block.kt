package builtin.nodes

import TextRange
import entityTree.EntityId

data class Block(
    val statements: List<StatementNode>,
    override val pos: TextRange,
    override val id: EntityId
): AstNode