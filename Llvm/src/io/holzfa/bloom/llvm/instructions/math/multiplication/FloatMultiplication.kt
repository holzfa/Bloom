package io.holzfa.bloom.llvm.instructions.math.multiplication

import io.holzfa.bloom.llvm.values.Value
import io.holzfa.bloom.llvm.instructions.Instruction

class FloatMultiplication(val left: Value, val right: Value) : Instruction {
    override val irCode get() = "fmul ${type.irCode} ${left.irCode}, ${right.irCode}"
    override val type get() = left.type
}