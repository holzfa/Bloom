package io.holzfa.bloom.llvm.types

object PointerType: Type {
    override fun ir(): String = "ptr"
}