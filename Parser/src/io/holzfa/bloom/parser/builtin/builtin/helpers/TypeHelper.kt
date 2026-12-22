package io.holzfa.bloom.parser.builtin.builtin.helpers

import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.builtin.nodes.types.GenericTypeData
import io.holzfa.bloom.parser.builtin.builtin.nodes.types.LambdaTypeData
import io.holzfa.bloom.parser.builtin.builtin.nodes.types.ScalarTypeData
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

fun parseType(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
    return if (reader.peek().type == SymbolTokenType.ParenthesisOpen) {
        parseLambda(reader, builder)
    } else {
        parseScalarOrGeneric(reader, builder)
    }
}
private fun parseScalarOrGeneric(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
    val start = reader.currentPos
    val name = parseIdentifier(reader) ?: return null

    if (reader.isNext(SymbolTokenType.LessThan)) {
        val generics = parseContainedList(SymbolTokenType.LessThan, SymbolTokenType.GreaterThan, reader) {
            parseType(reader, builder)
        } ?: return null

        val isNullable = reader.hope(SymbolTokenType.Nullable) != null
        return builder.add(GenericTypeData(name, generics, isNullable, reader.range(start)))
    }

    val isNullable = reader.hope(SymbolTokenType.Nullable) != null
    return builder.add(ScalarTypeData(name, isNullable, reader.range(start)))
}

private fun parseLambda(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
    val start = reader.currentPos
    reader.expect(SymbolTokenType.ParenthesisOpen)

    val params = mutableListOf<EntityId>()
    while (!reader.isAtEnd && reader.hope(SymbolTokenType.ParenthesisClose) == null) {
        val type = parseType(reader, builder) ?: break
        params.add(type)
    }

    reader.expect(SymbolTokenType.Arrow)
    val isNullable = reader.hope(SymbolTokenType.Nullable) != null

    val returnType = parseType(reader, builder) ?: return null
    return builder.add(LambdaTypeData(params, returnType, isNullable, reader.range(start)))
}