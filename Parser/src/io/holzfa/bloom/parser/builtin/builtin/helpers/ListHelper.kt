package io.holzfa.bloom.parser.builtin.builtin.helpers

import io.holzfa.bloom.parser.builtin.ErrorTypeData
import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.lexer.TokenType
import io.holzfa.bloom.parser.builtin.builtin.nodes.ParameterData
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityList
import io.holzfa.bloom.entityTree.EntityTreeBuilder

fun <TItem>parseList(
    reader: ParserReader,
    separator: TokenType = SymbolTokenType.Comma,
    getItem: () -> TItem?
): List<TItem>? {
    val elements = mutableListOf<TItem>()
    while (!reader.isAtEnd) {
        val param = getItem() ?: break
        elements.add(param)

        if (reader.hope(separator) == null) break
    }

    return elements
}

fun <TItem>parseContainedList(
    startType: TokenType,
    endType: TokenType,
    reader: ParserReader,
    separator: TokenType = SymbolTokenType.Comma,
    getItem: () -> TItem?
): List<TItem>? {
    val elements = mutableListOf<TItem>()
    reader.hope(startType) ?: return null
    while (!reader.isAtEnd && !reader.isNext(endType)) {
        val param = getItem() ?: break
        elements.add(param)

        if (reader.hope(separator) == null) break
    }
    reader.expect(endType)

    return elements
}

fun parseExpressionList(startType: TokenType, endType: TokenType, reader: ParserReader, parser: Parser, builder: EntityTreeBuilder): EntityList? {
    return parseContainedList(startType, endType, reader) {
        parser.requestExpression(reader, builder)
    }
}

fun parseParameterList(reader: ParserReader, builder: EntityTreeBuilder): List<EntityId>? {
    return parseContainedList(SymbolTokenType.ParenthesisOpen, SymbolTokenType.ParenthesisClose, reader) {
        parseParameter(reader, builder)
    }
}

fun parseParameter(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
    val start = reader.currentPos

    val modifiers = parseModifiers(reader)
    val kind = parseVariableMod(reader)
    val name = parseIdentifier(reader) ?: return null
    reader.expect(SymbolTokenType.Colon)

    val typeStart = reader.currentPos
    val type = parseType(reader, builder) ?: builder.add(ErrorTypeData(reader.range(typeStart)))

    return builder.add(ParameterData(modifiers, kind, name, type, reader.range(start)))
}