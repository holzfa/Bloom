package builtin.nodes.statements

import builtin.nodes.ExpressionNode
import builtin.nodes.StatementNode
import TextRange
import builtin.nodes.Block
import entityTree.EntityId

data class WhileStatement(
    val condition: ExpressionNode?,
    val body: Block?,
    override val pos: TextRange,
    override val id: EntityId
): StatementNode