package io.holzfa.bloom.llvm.instructions.returns

import io.holzfa.bloom.llvm.values.Value
import io.holzfa.bloom.llvm.instructions.Instruction

class Return(val value: Value) : Instruction {
    override val type get() = null

    override val irCode get() = "ret ${value.type.irCode} ${value.irCode}"
}