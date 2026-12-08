package builtin.rules.declarations

import builtin.nodes.DeclarationNode
import DeclarationRule
import Parser
import ParserReader
import builtin.helpers.parseIdentifier
import builtin.helpers.parseModifiers
import builtin.helpers.parseType
import builtin.helpers.parseVariableMod
import builtin.nodes.Identifier
import builtin.nodes.declarations.VariableDeclaration
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityTree

class VariableDeclarationRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, tree: EntityTree): DeclarationNode? {
        val start = reader.currentPos
        val mods = parseModifiers(reader)
        val kind = parseVariableMod(reader) ?: return null

        val name = parseIdentifier(reader) ?: Identifier.empty
        val type = if (reader.hope(SymbolTokenType.Colon) != null) parseType(reader, tree) else null
        val init = if (reader.hope(SymbolTokenType.Assign) != null) parser.requestExpression(reader) else null

        return VariableDeclaration(mods, kind, name, type, init, reader.range(start), tree.uniqueId())
    }
}