package builtin.rules.declarations

import builtin.nodes.DeclarationNode
import DeclarationRule
import Parser
import ParserReader
import builtin.helpers.*
import builtin.nodes.declarations.FunctionDeclaration
import builtin.tokentypes.KeywordTokenType
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityTree

class FunctionRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, tree: EntityTree): DeclarationNode? {
        val start = reader.currentPos
        val mods = parseModifiers(reader)
        reader.hope(KeywordTokenType.Function) ?: return null

        val name = parseDeclarationName(reader, tree)
        val generics = parseGenericDeclaration(reader, tree)

        val parameters = parseParameterList(reader, tree)
        val returnType = if (reader.hope(SymbolTokenType.Arrow) != null) parseType(reader, tree) else null

        val body = parseBlock(reader, parser, tree)

        return FunctionDeclaration(mods, name, generics, parameters, returnType, body, reader.range(start), tree.uniqueId())
    }
}