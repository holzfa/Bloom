package builtin.helpers

import ParserReader
import builtin.nodes.TypeView
import builtin.nodes.types.GenericType
import builtin.nodes.types.LambdaType
import builtin.nodes.types.ScalarType
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityId
import entityTree.EntityTreeBuilder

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
        return builder.add(GenericType(name, generics, isNullable, reader.range(start)))
    }

    val isNullable = reader.hope(SymbolTokenType.Nullable) != null
    return builder.add(ScalarType(name, isNullable, reader.range(start)))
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
    return builder.add(LambdaType(params, returnType, isNullable, reader.range(start)))
}