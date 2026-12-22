package io.holzfa.bloom.llvm.variables

import io.holzfa.bloom.llvm.values.Value

interface Variable {
    fun allocCode() : String
    fun reference() : Value
}