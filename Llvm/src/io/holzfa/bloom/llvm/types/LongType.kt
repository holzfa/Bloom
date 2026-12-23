package io.holzfa.bloom.llvm.types

object LongType: Type {
    override fun ir(): String = "i64"
}