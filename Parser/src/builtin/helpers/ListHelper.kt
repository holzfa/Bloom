package builtin.helpers

import builtin.nodes.ErrorType
import builtin.nodes.ExpressionNode
import Parser
import ParserReader
import TokenType
import builtin.nodes.Parameter
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityTree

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

fun parseExpressionList(startType: TokenType, endType: TokenType, reader: ParserReader, parser: Parser): List<ExpressionNode>? {
    return parseContainedList(startType, endType, reader) {
        parser.requestExpression(reader)
    }
}

fun parseParameterList(reader: ParserReader, tree: EntityTree): List<Parameter>? {
    return parseContainedList(SymbolTokenType.ParenthesisOpen, SymbolTokenType.ParenthesisClose, reader) {
        parseParameter(reader, tree)
    }
}

fun parseParameter(reader: ParserReader, tree: EntityTree): Parameter? {
    val start = reader.currentPos

    val modifiers = parseModifiers(reader)
    val kind = parseVariableMod(reader)
    val name = parseIdentifier(reader) ?: return null
    reader.expect(SymbolTokenType.Colon)

    val typeStart = reader.currentPos
    val type = parseType(reader, tree) ?: ErrorType(reader.range(typeStart), tree.uniqueId())

    return Parameter(modifiers, kind, name, type, reader.range(start), tree.uniqueId())
}