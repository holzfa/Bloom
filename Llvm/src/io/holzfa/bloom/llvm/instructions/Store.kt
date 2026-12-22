package io.holzfa.bloom.llvm.instructions

import io.holzfa.bloom.llvm.values.Value

class Store(val value: Value, val destination: Value) : Instruction {
    override val irCode get(): String {
        return "store ${value.type.irCode} ${value.irCode}, ${destination.type.irCode} ${destination.irCode}"
    }
    override val type get() = null
}