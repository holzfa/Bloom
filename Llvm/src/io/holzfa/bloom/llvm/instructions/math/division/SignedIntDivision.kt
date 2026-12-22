package io.holzfa.bloom.llvm.instructions.math.division

import io.holzfa.bloom.llvm.values.Value
import io.holzfa.bloom.llvm.instructions.Instruction

class SignedIntDivision(val left: Value, val right: Value) : Instruction {
    override val irCode get() = "sdiv ${type.irCode} ${left.irCode}, ${right.irCode}"
    override val type get() = left.type
}