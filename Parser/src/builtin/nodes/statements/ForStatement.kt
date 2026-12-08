package builtin.nodes.statements

import builtin.nodes.ExpressionNode
import builtin.nodes.StatementNode
import TextRange
import builtin.nodes.Block
import builtin.nodes.Identifier
import entityTree.EntityId

data class ForStatement(
    val itemName: Identifier?,
    val collection: ExpressionNode?,
    val body: Block?,
    override val pos: TextRange,
    override val id: EntityId
): StatementNode