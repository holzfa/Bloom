package io.holzfa.bloom.llvm.values

import io.holzfa.bloom.llvm.types.IntType
import io.holzfa.bloom.llvm.types.Type

data class IntConst(
    val value: String,
): Value {
    override val type: Type = IntType
    constructor(value: Int) : this(value.toString())

    override fun ir(): String = value.replace("_", "")
}
