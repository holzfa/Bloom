package io.holzfa.bloom.llvm.values

import io.holzfa.bloom.llvm.types.Type

interface Value {
    val irCode : String
    val type : Type
}