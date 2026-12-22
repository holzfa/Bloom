package io.holzfa.bloom.llvm.instructions.returns

import io.holzfa.bloom.llvm.instructions.Instruction

class ReturnInt(val value: Int) : Instruction {
    override val type get() = null

    override val irCode get() = "ret i32 $value"
}