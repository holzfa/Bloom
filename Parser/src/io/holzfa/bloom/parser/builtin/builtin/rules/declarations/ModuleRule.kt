package io.holzfa.bloom.parser.builtin.builtin.rules.declarations

import io.holzfa.bloom.parser.builtin.DeclarationRule
import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.builtin.helpers.parsePath
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.ModuleData
import io.holzfa.bloom.lexer.builtin.tokentypes.KeywordTokenType
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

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