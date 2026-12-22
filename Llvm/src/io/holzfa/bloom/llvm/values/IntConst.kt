package io.holzfa.bloom.llvm.values

import io.holzfa.bloom.llvm.types.Type

class IntConst(val value: Int, override val type: Type) : Value {
    override val irCode get() = "$value"
}