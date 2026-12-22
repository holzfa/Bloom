package io.holzfa.bloom.llvm.types

object DoubleType : Type {
    override val isFloatingPointType get() = true
    override val irCode get() = "double"
}