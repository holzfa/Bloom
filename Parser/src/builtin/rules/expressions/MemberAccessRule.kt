package builtin.rules.expressions

import builtin.nodes.ExpressionNode
import ExpressionRule
import Parser
import ParserReader
import PostExpressionRule
import builtin.nodes.expressions.MemberAccessExpression
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityTree
import kotlin.reflect.KClass

class MemberAccessRule(override val parser: Parser): PostExpressionRule {
    override fun tryExpression(reader: ParserReader, expression: ExpressionNode, tree: EntityTree): ExpressionNode? {
        val start = reader.currentPos

        if (reader.hope(SymbolTokenType.Dot) == null) return null
        val child = parser.requestExpression(reader, allowedChildren)

        return MemberAccessExpression(expression, child, reader.range(start), tree.uniqueId())
    }

    companion object {
        val allowedChildren = setOf<KClass<out ExpressionRule>>(
            MemberAccessRule::class,
            IdentifierRule::class,
            CallRule::class,
            IndexRule::class,
            PostfixUnaryRule::class
        )
    }
}