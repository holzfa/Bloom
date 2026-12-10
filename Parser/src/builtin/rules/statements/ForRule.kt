package builtin.rules.statements

import Parser
import ParserReader
import builtin.nodes.StatementView
import StatementRule
import builtin.helpers.parseBlock
import builtin.helpers.parseIdentifier
import builtin.nodes.statements.ForData
import builtin.tokentypes.KeywordTokenType
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityId
import entityTree.EntityTreeBuilder

class ForRule(override val parser: Parser): StatementRule {
    override fun tryStatement(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos
        reader.hope(KeywordTokenType.For) ?: return null

        reader.expect(SymbolTokenType.ParenthesisOpen)
        val itemName = parseIdentifier(reader)
        reader.expect(KeywordTokenType.In)
        val collection = parser.requestExpression(reader, builder)
        reader.expect(SymbolTokenType.ParenthesisClose)

        val body = parseBlock(reader, parser, builder, bracedOnly = true)

        return builder.add(ForData(itemName, collection, body, reader.range(start)))
    }
}