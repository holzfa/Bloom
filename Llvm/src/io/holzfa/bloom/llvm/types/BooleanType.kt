package io.holzfa.bloom.llvm.types

object BooleanType: Type {
    override fun ir(): String = "i1"
}