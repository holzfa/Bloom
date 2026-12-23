package io.holzfa.bloom.llvm.instructions

import io.holzfa.bloom.llvm.types.Type

data class Allocate(val name: String, val type: Type): Instruction {
    override fun ir(): String = ""
}