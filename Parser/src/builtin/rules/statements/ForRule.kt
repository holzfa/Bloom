package builtin.rules.statements

import Parser
import ParserReader
import builtin.nodes.StatementNode
import StatementRule
import builtin.helpers.parseBlock
import builtin.helpers.parseIdentifier
import builtin.nodes.statements.ForStatement
import builtin.tokentypes.KeywordTokenType
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityTree

class ForRule(override val parser: Parser): StatementRule {
    override fun tryStatement(reader: ParserReader, tree: EntityTree): StatementNode? {
        val start = reader.currentPos
        reader.hope(KeywordTokenType.For) ?: return null

        reader.expect(SymbolTokenType.ParenthesisOpen)
        val itemName = parseIdentifier(reader)
        reader.expect(KeywordTokenType.In)
        val collection = parser.requestExpression(reader)
        reader.expect(SymbolTokenType.ParenthesisClose)

        val body = parseBlock(reader, parser, tree, bracedOnly = true)

        return ForStatement(itemName, collection, body, reader.range(start), tree.uniqueId())
    }
}