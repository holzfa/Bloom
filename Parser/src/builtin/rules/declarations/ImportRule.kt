package builtin.rules.declarations

import DeclarationRule
import Parser
import ParserReader
import builtin.helpers.parseIdentifier
import builtin.helpers.parseList
import builtin.helpers.parsePath
import builtin.nodes.declarations.ImportData
import builtin.tokentypes.KeywordTokenType
import entityTree.EntityTreeBuilder

internal class ImportRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, builder: EntityTreeBuilder): ImportData? {
        val startType = reader.peek().type
        if (startType != KeywordTokenType.Import && startType != KeywordTokenType.From) return null

        val start = reader.currentPos
        reader.advance()

        if (startType == KeywordTokenType.Import) {
            val path = parsePath(reader)
            reader.expectTerminator()

            return if (path != null) {
                ImportData(path, null, reader.range(start))
            } else {
                null
            }
        } else {
            val path = parsePath(reader) ?: return null

            reader.expect(KeywordTokenType.Import) ?: return null
            val selection = parseList(reader) { parseIdentifier(reader) }

            return ImportData(path, selection, reader.range(start))
        }
    }
}