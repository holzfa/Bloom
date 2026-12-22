package builtin.rules.statements

import Parser
import ParserReader
import StatementRule
import builtin.nodes.statements.ReturnData
import io.holzfa.bloom.lexer.builtin.tokentypes.KeywordTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

class ReturnRule(override val parser: Parser): StatementRule {
    override fun tryStatement(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos

        if (reader.hope(KeywordTokenType.Return) == null) return null
        val expr = parser.requestExpression(reader, builder)

        return builder.add(ReturnData(expr, reader.range(start)))
    }
}