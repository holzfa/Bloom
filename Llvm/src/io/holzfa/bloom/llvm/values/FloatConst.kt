package io.holzfa.bloom.llvm.values

import io.holzfa.bloom.llvm.types.FloatType
import io.holzfa.bloom.llvm.types.Type

data class FloatConst(
    val value: String,
): Value {
    override val type: Type = FloatType
    constructor(value: Float) : this(value.toString())

    override fun ir(): String = value.replace("_", "")
}
