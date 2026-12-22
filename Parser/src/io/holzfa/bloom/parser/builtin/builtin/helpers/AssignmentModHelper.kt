package io.holzfa.bloom.parser.builtin.builtin.helpers

import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.builtin.nodes.AssignmentModifier
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType

fun parseAssignmentMod(reader: ParserReader): AssignmentModifier? {
    val result = when (reader.peek().type) {
        SymbolTokenType.Assign -> AssignmentModifier.Assign

        SymbolTokenType.AddAssign -> AssignmentModifier.PlusAssign
        SymbolTokenType.SubtractAssign -> AssignmentModifier.MinusAssign
        SymbolTokenType.MultiplyAssign -> AssignmentModifier.MultiplyAssign
        SymbolTokenType.DivideAssign -> AssignmentModifier.DivideAssign
        SymbolTokenType.ModuloAssign -> AssignmentModifier.ModuloAssign

        SymbolTokenType.AndAssign -> AssignmentModifier.AndAssign
        SymbolTokenType.OrAssign -> AssignmentModifier.OrAssign
        SymbolTokenType.XorAssign -> AssignmentModifier.XorAssign

        SymbolTokenType.LeftShiftAssign -> AssignmentModifier.LeftShiftAssign

        else -> null
    }

    return if (result != null) {
        reader.advance()
        result
    } else {
        if (reader.hasSequence(SymbolTokenType.GreaterThan, SymbolTokenType.GreaterThan, SymbolTokenType.Assign)) {
            for (i in 1..3) reader.advance()
            AssignmentModifier.RightShiftAssign
        } else null
    }
}