package io.holzfa.bloom.parser.builtin.builtin.rules.statements

import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.StatementRule
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseAssignmentMod
import io.holzfa.bloom.parser.builtin.builtin.nodes.statements.AssignmentData
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

class AssignmentRule(override val parser: Parser): StatementRule {
    override fun tryStatement(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos

        val operand = parser.requestExpression(reader, builder) ?: return null
        val mod = parseAssignmentMod(reader) ?: return null
        val value = parser.requestExpression(reader, builder)

        return builder.add(AssignmentData(operand, mod, value, reader.range(start)))
    }
}