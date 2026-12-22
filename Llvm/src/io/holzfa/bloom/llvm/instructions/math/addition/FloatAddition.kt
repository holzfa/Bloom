package io.holzfa.bloom.llvm.instructions.math.addition

import io.holzfa.bloom.llvm.values.Value
import io.holzfa.bloom.llvm.instructions.Instruction

class FloatAddition(val left: Value, val right: Value) : Instruction {
    override val irCode get() = "fadd ${type.irCode} ${left.irCode}, ${right.irCode}"
    override val type get() = left.type
}