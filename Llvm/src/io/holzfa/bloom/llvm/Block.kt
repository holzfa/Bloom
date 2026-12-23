package io.holzfa.bloom.llvm

import io.holzfa.bloom.llvm.builders.FunctionBuilder
import io.holzfa.bloom.llvm.instructions.Instruction

@ConsistentCopyVisibility
data class Block internal constructor(
    /** Null means it is the entry block */
    val name: String?,
    val instructions: List<Instruction>
): IrEmitter {
    override fun ir(): String {
        return "" // ToDo: awdawdawdawd
    }
}
