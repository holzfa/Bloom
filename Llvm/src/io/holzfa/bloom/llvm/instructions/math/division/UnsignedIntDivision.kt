package io.holzfa.bloom.llvm.instructions.math.division

import io.holzfa.bloom.llvm.values.Value
import io.holzfa.bloom.llvm.instructions.Instruction

class UnsignedIntDivision(val left: Value, val right: Value) : Instruction {
    override val irCode get() = "udiv ${type.irCode} ${left.irCode}, ${right.irCode}"
    override val type get() = left.type
}