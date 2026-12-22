package io.holzfa.bloom.llvm.instructions

import io.holzfa.bloom.llvm.types.Pointer
import io.holzfa.bloom.llvm.values.Value

class Load(val value: Value) : Instruction {
    override val irCode get() = "load ${type.irCode}, ${value.type.irCode} ${value.irCode}"
    override val type get() = (value.type as Pointer).element
}