package io.holzfa.bloom.llvm.values

import io.holzfa.bloom.llvm.types.Type

data class Null(override val type: Type) : Value {
    override val irCode get() = "null"
}