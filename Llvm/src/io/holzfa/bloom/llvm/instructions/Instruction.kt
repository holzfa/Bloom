package io.holzfa.bloom.llvm.instructions

import io.holzfa.bloom.llvm.types.Type

interface Instruction {
    val irCode: String
    val type: Type?
}