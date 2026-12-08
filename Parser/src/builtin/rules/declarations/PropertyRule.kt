package builtin.rules.declarations

import builtin.nodes.DeclarationNode
import DeclarationRule
import Parser
import ParserReader
import TokenType
import builtin.helpers.parseBlock
import builtin.helpers.parseDeclarationName
import builtin.helpers.parseModifiers
import builtin.helpers.parseType
import builtin.nodes.PropertyAccessor
import builtin.nodes.declarations.PropertyDeclaration
import builtin.tokentypes.KeywordTokenType
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityTree

class PropertyRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, tree: EntityTree): DeclarationNode? {
        val start = reader.currentPos
        val mods = parseModifiers(reader)
        reader.hope(KeywordTokenType.Property) ?: return null

        val name = parseDeclarationName(reader, tree)
        val type = if (reader.hope(SymbolTokenType.Colon) != null) parseType(reader, tree) else null

        val accessors = parseAccessors(reader, tree)
        val init = if (reader.hope(SymbolTokenType.Assign) != null) parser.requestExpression(reader) else null

        return PropertyDeclaration(mods, name, type, accessors.first, accessors.second, init, reader.range(start), tree.uniqueId())
    }

    private fun parseAccessors(reader: ParserReader, tree: EntityTree): Pair<PropertyAccessor?, PropertyAccessor?> {
        if (reader.hope(SymbolTokenType.BraceOpen) != null) {
            val getAccessor: (TokenType) -> PropertyAccessor? = {
                val accessorStart = reader.currentPos

                if (reader.hope(it) != null) {
                    val body = parseBlock(reader, parser, tree)

                    PropertyAccessor(body, reader.range(accessorStart), tree.uniqueId())
                } else null
            }

            val getter = getAccessor(KeywordTokenType.Get)
            val setter = getAccessor(KeywordTokenType.Set)

            reader.expect(SymbolTokenType.BraceClose)

            return Pair(getter, setter)
        } else {
            return Pair(null, null)
        }
    }
}