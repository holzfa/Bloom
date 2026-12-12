package builtin.rules.declarations

import DeclarationRule
import Parser
import ParserReader
import builtin.helpers.parseIdentifier
import builtin.helpers.parseModifiers
import builtin.helpers.parseString
import builtin.helpers.parseType
import builtin.helpers.parseVariableMod
import builtin.nodes.Identifier
import builtin.nodes.declarations.VariableDeclarationData
import builtin.tokentypes.SymbolTokenType
import empty
import entityTree.EntityId
import entityTree.EntityTreeBuilder

class VariableDeclarationRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos
        val mods = parseModifiers(reader)
        val kind = parseVariableMod(reader) ?: return null

        val name = parseString(reader) ?: String.empty
        val type = if (reader.hope(SymbolTokenType.Colon) != null) parseType(reader, builder) else null
        val init = if (reader.hope(SymbolTokenType.Assign) != null) parser.requestExpression(reader, builder) else null

        return builder.add(VariableDeclarationData(mods, kind, name, type, init, reader.range(start)))
    }
}