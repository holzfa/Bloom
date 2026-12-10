package builtin.rules.declarations

import builtin.nodes.DeclarationView
import DeclarationRule
import Parser
import ParserReader
import builtin.helpers.parseInstanceBody
import builtin.nodes.declarations.ComplementObjectData
import builtin.tokentypes.KeywordTokenType
import entityTree.EntityId
import entityTree.EntityTreeBuilder

class ComplementObjectRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos
        if (reader.hope(KeywordTokenType.Object) == null) return null

        // We cannot let it continue with a missing body
        val body = parseInstanceBody(reader, parser, builder) ?: return null

        return builder.add(ComplementObjectData(body, reader.range(start)))
    }
}