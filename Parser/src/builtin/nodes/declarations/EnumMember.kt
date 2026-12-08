package builtin.nodes.declarations

import builtin.nodes.AstNode
import builtin.nodes.ExpressionNode
import TextRange
import builtin.nodes.Identifier
import entityTree.EntityId

data class EnumMember(
    val name: Identifier,
    val values: List<ExpressionNode>?,
    val initializer: ExpressionNode?,
    override val pos: TextRange,
    override val id: EntityId
): AstNode {
    override fun toString(): String =
        "$name" + (if (!values.isNullOrEmpty())
            "(${values.joinToString()})"
        else "") + if (initializer != null)
            " = $initializer"
        else ""
}