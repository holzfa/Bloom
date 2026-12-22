package io.holzfa.bloom.llvm.types

object BooleanType : Type {
    override val isIntegerType get() = true
    override val irCode get() = "i1"
}
