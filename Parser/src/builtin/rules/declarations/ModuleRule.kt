package builtin.rules.declarations

import builtin.nodes.DeclarationNode
import DeclarationRule
import Parser
import ParserReader
import builtin.helpers.parsePath
import builtin.nodes.declarations.ModuleDeclaration
import builtin.tokentypes.KeywordTokenType
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityTree

internal class ModuleRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, tree: EntityTree): ModuleDeclaration? {
        val startType = reader.peek().type
        if (startType != KeywordTokenType.Module) return null

        val start = reader.currentPos
        reader.advance()

        val path = parsePath(reader) ?: return null

        val declarations = mutableListOf<DeclarationNode>()
        if (!reader.isNext(SymbolTokenType.BraceOpen)) {
            // Single module
            reader.expectTerminator()
            declarations.addAll(parser.requestDeclarationsUntil(reader) { false })
        } else {
            // Scoped module
            reader.expect(SymbolTokenType.BraceOpen)
            declarations.addAll(parser.requestDeclarationsUntil(reader) { !reader.isNext(SymbolTokenType.BraceClose) })
            reader.expect(SymbolTokenType.BraceClose)
        }
        return ModuleDeclaration(path, declarations, reader.range(start), tree.uniqueId())
    }
}