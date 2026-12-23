package io.holzfa.bloom.llvm.types

object VoidType: Type {
    override fun ir(): String = "void"
}