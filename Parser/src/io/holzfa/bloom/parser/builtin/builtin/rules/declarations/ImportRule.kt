package io.holzfa.bloom.parser.builtin.builtin.rules.declarations

import io.holzfa.bloom.parser.builtin.DeclarationRule
import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseList
import io.holzfa.bloom.parser.builtin.builtin.helpers.parsePath
import io.holzfa.bloom.parser.builtin.builtin.helpers.parseString
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.ImportData
import io.holzfa.bloom.lexer.builtin.tokentypes.KeywordTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

internal class ImportRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val startType = reader.peek().type
        if (startType != KeywordTokenType.Import && startType != KeywordTokenType.From) return null

        val start = reader.currentPos
        reader.advance()

        if (startType == KeywordTokenType.Import) {
            val path = parsePath(reader)
            reader.expectTerminator()

            return if (path != null) {
                builder.add(ImportData(path, null, reader.range(start)))
            } else {
                null
            }
        } else {
            val path = parsePath(reader) ?: return null

            reader.expect(KeywordTokenType.Import) ?: return null
            val selection = parseList(reader) { parseString(reader) }

            return builder.add(ImportData(path, selection, reader.range(start)))
        }
    }
}