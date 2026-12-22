package io.holzfa.bloom.llvm.values

import io.holzfa.bloom.llvm.types.Pointer
import io.holzfa.bloom.llvm.types.Type

data class GlobalValueRef(val name: String, val globalType: Type) : Value {
    override val type get() = Pointer(globalType)

    override val irCode get() = "@$name"
}