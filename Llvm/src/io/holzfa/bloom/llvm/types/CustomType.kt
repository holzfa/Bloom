package io.holzfa.bloom.llvm.types

class CustomType(val code: String) : Type {
    override val irCode get() = code
}
