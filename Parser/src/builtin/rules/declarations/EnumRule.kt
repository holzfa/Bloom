package builtin.rules.declarations

import builtin.nodes.DeclarationNode
import DeclarationRule
import Parser
import ParserReader
import builtin.helpers.*
import builtin.nodes.declarations.EnumDeclaration
import builtin.tokentypes.KeywordTokenType
import builtin.tokentypes.SymbolTokenType
import empty
import entityTree.EntityTree

class EnumRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, tree: EntityTree): DeclarationNode? {
        val start = reader.currentPos
        val mods = parseModifiers(reader)
        if (reader.hope(KeywordTokenType.Enum) == null) return null

        val name = parseString(reader) ?: String.empty
        val parameters = parseParameterList(reader, tree)

        val base = if (reader.hope(SymbolTokenType.Colon) != null) parseBase(reader, parser, tree)
                   else null

        val members = parseContainedList(SymbolTokenType.SquareOpen, SymbolTokenType.SquareClose, reader) {
            parseEnumMember(reader, parser, tree)
        }
        val declarations = parseInstanceBody(reader, parser)

        return EnumDeclaration(mods, name, parameters, base, members, declarations, reader.range(start), tree.uniqueId())
    }
}