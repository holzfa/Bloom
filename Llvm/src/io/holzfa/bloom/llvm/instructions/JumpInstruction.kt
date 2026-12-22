package io.holzfa.bloom.llvm.instructions

import io.holzfa.bloom.llvm.Label

class JumpInstruction(val label: Label) : Instruction {
    override val irCode get() = "br label %${label.name}"
    override val type get() = null
}
