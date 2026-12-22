package io.holzfa.bloom.llvm.types

data class Pointer(val element: Type) : Type {
    override val irCode get() = "ptr"
}
