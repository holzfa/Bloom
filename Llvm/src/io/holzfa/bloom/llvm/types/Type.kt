package io.holzfa.bloom.llvm.types

interface Type {
    val irCode: String
    val isFloatingPointType: Boolean get() = false
    val isIntegerType : Boolean get() = false
}