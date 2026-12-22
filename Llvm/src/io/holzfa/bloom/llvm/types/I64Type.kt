package io.holzfa.bloom.llvm.types

object I64Type : Type {
    override val isIntegerType get() = true

    override val irCode get() = "i64"
}