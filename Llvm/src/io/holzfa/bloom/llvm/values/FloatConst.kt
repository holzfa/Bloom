package io.holzfa.bloom.llvm.values

import io.holzfa.bloom.llvm.types.Type

class FloatConst(val value: Float, override val type: Type) : Value {
    override val irCode get() = "$value"
}