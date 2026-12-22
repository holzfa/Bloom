package builtin.rules.expressions

import Parser
import ParserReader
import PreExpressionRule
import builtin.helpers.parseBlock
import builtin.helpers.parseMatchMember
import builtin.nodes.expressions.MatchData
import io.holzfa.bloom.lexer.builtin.tokentypes.KeywordTokenType
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

class MatchRule(override val parser: Parser): PreExpressionRule {
    override fun tryExpression(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos

        reader.hope(KeywordTokenType.Match) ?: return null
        reader.hope(SymbolTokenType.ParenthesisOpen) ?: return null
        val target = parser.requestExpression(reader, builder)
        reader.expect(SymbolTokenType.ParenthesisClose)

        reader.expect(SymbolTokenType.BraceOpen)
        val members = mutableListOf<EntityId>()
        while (!reader.isAtEnd && !reader.isNext(SymbolTokenType.BraceClose, KeywordTokenType.Else)) {
            val member = parseMatchMember(reader, parser, builder)
            if (member != null) {
                members.add(member)
                while (reader.hope(SymbolTokenType.Semicolon) != null) { /* optional separators */ }
            }
            else break
        }

        var default: EntityId? = null
        if (reader.hope(KeywordTokenType.Else) != null) {
            default = parseBlock(reader, parser, builder)
        }
        reader.expect(SymbolTokenType.BraceClose)

        return builder.add(MatchData(target, members, default, reader.range(start)))
    }
}