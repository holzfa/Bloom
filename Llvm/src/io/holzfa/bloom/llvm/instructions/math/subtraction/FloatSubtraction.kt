package io.holzfa.bloom.llvm.instructions.math.subtraction

import io.holzfa.bloom.llvm.values.Value
import io.holzfa.bloom.llvm.instructions.Instruction

class FloatSubtraction(val left: Value, val right: Value) : Instruction {
    override val irCode get() = "fsub ${type.irCode} ${left.irCode}, ${right.irCode}"
    override val type get() = left.type
}