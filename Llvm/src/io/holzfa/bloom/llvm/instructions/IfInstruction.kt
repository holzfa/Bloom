package io.holzfa.bloom.llvm.instructions

import io.holzfa.bloom.llvm.values.Value
import io.holzfa.bloom.llvm.BlockBuilder

class IfInstruction(val condition: Value, val yesLabel: BlockBuilder, val noLabel: BlockBuilder) : Instruction {
    override val irCode get() = "br ${condition.type.irCode} ${condition.irCode}, label %${yesLabel.name}, label %${noLabel.name}"
    override val type get() = null
}