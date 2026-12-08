package builtin.nodes.expressions

import builtin.nodes.ExpressionView
import TextRange
import builtin.nodes.BlockData

data class CallExpression(
    val callee: ExpressionView,
    val generics: List<String>?,
    val parameters: EntityList<ExpressionView>?,
    val body: BlockData?,
    override val pos: TextRange
): ExpressionView
