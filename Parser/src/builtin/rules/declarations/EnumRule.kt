package builtin.rules.declarations

import DeclarationRule
import Parser
import ParserReader
import builtin.helpers.*
import builtin.nodes.declarations.EnumData
import io.holzfa.bloom.lexer.builtin.tokentypes.KeywordTokenType
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder
import io.holzfa.bloom.empty

class EnumRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val start = reader.currentPos
        val mods = parseModifiers(reader)
        if (reader.hope(KeywordTokenType.Enum) == null) return null

        val name = parseString(reader) ?: String.empty
        val parameters = parseParameterList(reader, builder)

        val base = if (reader.hope(SymbolTokenType.Colon) != null) parseBase(reader, parser, builder)
                   else null

        val members = parseContainedList(SymbolTokenType.SquareOpen, SymbolTokenType.SquareClose, reader) {
            parseEnumMember(reader, parser, builder)
        }
        val declarations = parseInstanceBody(reader, parser, builder)

        return builder.add(EnumData(mods, name, parameters, base, members, declarations, reader.range(start)))
    }
}