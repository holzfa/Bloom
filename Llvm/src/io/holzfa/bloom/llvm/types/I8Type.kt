package io.holzfa.bloom.llvm.types

object I8Type : Type {
    override val isIntegerType get() = true
    override val irCode get() = "i8"
}
