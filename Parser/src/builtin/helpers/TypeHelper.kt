package builtin.helpers

import ParserReader
import builtin.nodes.TypeNode
import builtin.nodes.types.GenericType
import builtin.nodes.types.LambdaType
import builtin.nodes.types.ScalarType
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityTree

fun parseType(reader: ParserReader, tree: EntityTree): TypeNode? {
    return if (reader.peek().type == SymbolTokenType.ParenthesisOpen) {
        parseLambda(reader, tree)
    } else {
        parseScalarOrGeneric(reader, tree)
    }
}
private fun parseScalarOrGeneric(reader: ParserReader, tree: EntityTree): TypeNode? {
    val start = reader.currentPos
    val name = parseIdentifier(reader) ?: return null

    if (reader.isNext(SymbolTokenType.LessThan)) {
        val generics = parseContainedList(SymbolTokenType.LessThan, SymbolTokenType.GreaterThan, reader) {
            parseType(reader, tree)
        } ?: return null

        val isNullable = reader.hope(SymbolTokenType.Nullable) != null
        return GenericType(name, generics, isNullable, reader.range(start), tree.uniqueId())
    }

    val isNullable = reader.hope(SymbolTokenType.Nullable) != null
    return ScalarType(name, isNullable, reader.range(start), tree.uniqueId())
}

private fun parseLambda(reader: ParserReader, tree: EntityTree): LambdaType? {
    val start = reader.currentPos
    reader.expect(SymbolTokenType.ParenthesisOpen)

    val params = mutableListOf<TypeNode>()
    while (!reader.isAtEnd && reader.hope(SymbolTokenType.ParenthesisClose) == null) {
        val type = parseType(reader, tree) ?: break
        params.add(type)
    }

    reader.expect(SymbolTokenType.Arrow)
    val isNullable = reader.hope(SymbolTokenType.Nullable) != null

    val returnType = parseType(reader, tree) ?: return null
    return LambdaType(params, returnType, isNullable, reader.range(start), tree.uniqueId())
}