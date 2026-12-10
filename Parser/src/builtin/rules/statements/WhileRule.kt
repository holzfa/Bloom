package builtin.rules.statements

import Parser
import ParserReader
import builtin.nodes.StatementView
import StatementRule
import builtin.helpers.parseBlock
import builtin.nodes.statements.WhileData
import builtin.tokentypes.KeywordTokenType
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityId
import entityTree.EntityTreeBuilder

class WhileRule(override val parser: Parser): StatementRule {
    override fun tryStatement(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos
        reader.hope(KeywordTokenType.While) ?: return null

        reader.expect(SymbolTokenType.ParenthesisOpen)
        val condition = parser.requestExpression(reader, builder)
        reader.expect(SymbolTokenType.ParenthesisClose)

        val body = parseBlock(reader, parser, builder)

        return builder.add(WhileData(condition, body, reader.range(start)))
    }
}