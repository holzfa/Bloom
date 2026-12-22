package io.holzfa.bloom.llvm.values

import io.holzfa.bloom.llvm.types.Type

data class LocalValueRef(val name: String, override val type: Type) : Value {
    override val irCode get() = "%$name"
}
