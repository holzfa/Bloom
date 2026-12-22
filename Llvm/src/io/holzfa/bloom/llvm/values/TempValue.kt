package io.holzfa.bloom.llvm.values

import io.holzfa.bloom.llvm.instructions.Instruction

class TempValue(val name: String, val value: Instruction) : Instruction {
    override val irCode get(): String = "%$name = ${value.irCode}"
    val reference get() = LocalValueRef(name, value.type!!)
    override val type get() = value.type!!
}