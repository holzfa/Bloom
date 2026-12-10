package builtin.rules.expressions

import builtin.nodes.ExpressionView
import ExpressionRule
import Parser
import ParserReader
import PostExpressionRule
import builtin.nodes.expressions.MemberAccessData
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityId
import entityTree.EntityTreeBuilder
import kotlin.reflect.KClass

class MemberAccessRule(override val parser: Parser): PostExpressionRule {
    override fun tryExpression(reader: ParserReader, expression: EntityId, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos

        if (reader.hope(SymbolTokenType.Dot) == null) return null
        val child = parser.requestExpression(reader, builder, allowed =  allowedChildren)

        return builder.add(MemberAccessData(expression, child, reader.range(start)))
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