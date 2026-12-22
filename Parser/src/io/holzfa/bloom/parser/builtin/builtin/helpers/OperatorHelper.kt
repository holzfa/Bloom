package io.holzfa.bloom.parser.builtin.builtin.helpers

import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.builtin.nodes.BinaryOperator
import io.holzfa.bloom.parser.builtin.builtin.nodes.UnaryOperator
import io.holzfa.bloom.lexer.builtin.tokentypes.KeywordTokenType
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType

fun parseBinaryOperator(reader: ParserReader): BinaryOperator? {
    val tokenType = reader.peek().type

    val result = when (tokenType) {
        SymbolTokenType.Equality        -> BinaryOperator.Equality
        SymbolTokenType.Inequality      -> BinaryOperator.Inequality
        SymbolTokenType.LessThanEqual   -> BinaryOperator.LessThanEqual
        SymbolTokenType.LogicalAnd      -> BinaryOperator.LogicalAnd
        SymbolTokenType.LogicalOr       -> BinaryOperator.LogicalOr
        SymbolTokenType.LogicalXor      -> BinaryOperator.LogicalXor
        SymbolTokenType.LeftShift       -> BinaryOperator.LeftShift
        SymbolTokenType.Add             -> BinaryOperator.Add
        SymbolTokenType.Subtract        -> BinaryOperator.Subtract
        SymbolTokenType.Multiply        -> BinaryOperator.Multiply
        SymbolTokenType.Divide          -> BinaryOperator.Divide
        SymbolTokenType.Modulo          -> BinaryOperator.Modulo
        SymbolTokenType.LessThan        -> BinaryOperator.LessThan
        SymbolTokenType.GreaterThan     -> {
            if (reader.peek(1).type == SymbolTokenType.GreaterThan) {
                reader.advance()
                BinaryOperator.RightShift
            }
            else BinaryOperator.GreaterThan
        }
        SymbolTokenType.LogicalNot      -> BinaryOperator.LogicalNot
        SymbolTokenType.BitwiseAnd      -> BinaryOperator.BitwiseAnd
        SymbolTokenType.BitwiseOr       -> BinaryOperator.BitwiseOr
        SymbolTokenType.BitwiseXor      -> BinaryOperator.BitwiseXor
        KeywordTokenType.Is             -> BinaryOperator.Is
        KeywordTokenType.As             -> BinaryOperator.As
        else -> null
    }
    if (result != null) reader.advance()
    return result
}

fun parseUnaryOperator(reader: ParserReader): UnaryOperator? {
    val tokenType = reader.peek().type

    val result = when (tokenType) {
        SymbolTokenType.Add -> UnaryOperator.Plus
        SymbolTokenType.Subtract -> UnaryOperator.Minus
        SymbolTokenType.Multiply -> UnaryOperator.Multiply
        SymbolTokenType.Divide -> UnaryOperator.Divide
        SymbolTokenType.Modulo -> UnaryOperator.Modulo
        SymbolTokenType.NumberOf -> UnaryOperator.NumberOf
        SymbolTokenType.LessThan -> UnaryOperator.LessThan
        SymbolTokenType.GreaterThan -> UnaryOperator.GreaterThan
        SymbolTokenType.LogicalNot -> UnaryOperator.LogicalNot
        SymbolTokenType.BitwiseAnd -> UnaryOperator.BitwiseAnd
        SymbolTokenType.BitwiseOr -> UnaryOperator.BitwiseOr
        SymbolTokenType.BitwiseXor -> UnaryOperator.BitwiseXor
        else -> null
    }
    if (result != null) reader.advance()
    return result
}