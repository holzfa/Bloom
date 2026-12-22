package io.holzfa.bloom.llvm.instructions.comparisons

import io.holzfa.bloom.llvm.types.BooleanType
import io.holzfa.bloom.llvm.values.Value
import io.holzfa.bloom.llvm.instructions.Instruction

data class Comparison(val comparisonType: ComparisonType, val left: Value, val right: Value) : Instruction {
    override val irCode get() = "icmp ${comparisonType.code} ${left.type.irCode} ${left.irCode}, ${right.irCode}"
    override val type get() = BooleanType
}
