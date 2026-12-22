package io.holzfa.bloom.llvm.types

object FloatType : Type {
    override val isFloatingPointType get() = true
    override val irCode get() = "float"
}