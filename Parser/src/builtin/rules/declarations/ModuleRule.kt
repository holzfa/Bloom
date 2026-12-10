package builtin.rules.declarations

import builtin.nodes.DeclarationView
import DeclarationRule
import Parser
import ParserReader
import builtin.helpers.parsePath
import builtin.nodes.declarations.ModuleData
import builtin.tokentypes.KeywordTokenType
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityId
import entityTree.EntityTreeBuilder

internal class ModuleRule(override val parser: Parser): DeclarationRule {
    override fun tryDeclaration(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        val startType = reader.peek().type
        if (startType != KeywordTokenType.Module) return null

        val start = reader.currentPos
        reader.advance()

        val path = parsePath(reader) ?: return null

        val declarations = mutableListOf<EntityId>()
        if (!reader.isNext(SymbolTokenType.BraceOpen)) {
            // Single module
            reader.expectTerminator()
            declarations.addAll(parser.requestDeclarationsUntil(reader, builder) { false })
        } else {
            // Scoped module
            reader.expect(SymbolTokenType.BraceOpen)
            declarations.addAll(parser.requestDeclarationsUntil(reader, builder) { !reader.isNext(SymbolTokenType.BraceClose) })
            reader.expect(SymbolTokenType.BraceClose)
        }
        return builder.add(ModuleData(path, declarations, reader.range(start)))
    }
}