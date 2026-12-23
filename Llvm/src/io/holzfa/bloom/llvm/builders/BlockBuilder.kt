package io.holzfa.bloom.llvm.builders

import io.holzfa.bloom.llvm.Block
import io.holzfa.bloom.llvm.instructions.Instruction

class BlockBuilder internal constructor(val name: String) {
    val instructions: MutableList<Instruction> = mutableListOf()


    fun add(instruction: Instruction) { instructions.add(instruction) }


    fun build(): Block = Block(name, instructions)
}