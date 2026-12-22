package io.holzfa.bloom.parser.builtin.builtin.rules.expressions

import io.holzfa.bloom.parser.builtin.ExpressionRule
import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.PostExpressionRule
import io.holzfa.bloom.parser.builtin.builtin.nodes.expressions.MemberAccessData
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder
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