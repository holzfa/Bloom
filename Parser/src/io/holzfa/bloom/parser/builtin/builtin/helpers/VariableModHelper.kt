package io.holzfa.bloom.parser.builtin.builtin.helpers

import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.builtin.nodes.VariableModifier
import io.holzfa.bloom.lexer.builtin.tokentypes.KeywordTokenType

fun parseVariableMod(reader: ParserReader): VariableModifier? {
    if (reader.hope(KeywordTokenType.Const) != null) return VariableModifier.Const
    if (reader.hope(KeywordTokenType.Val) != null) return VariableModifier.Val
    if (reader.hope(KeywordTokenType.Var) != null) return VariableModifier.Var

    return null
}