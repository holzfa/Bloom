package io.holzfa.bloom.llvm.types

object ByteType: Type {
    override fun ir(): String = "i8"
}