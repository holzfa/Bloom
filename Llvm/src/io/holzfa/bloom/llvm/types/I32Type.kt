package io.holzfa.bloom.llvm.types

object I32Type : Type {
    override val isIntegerType get() = true
    override val irCode get() = "i32"
}