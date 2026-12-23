package io.holzfa.bloom.llvm.values

import io.holzfa.bloom.llvm.types.ArrayType
import io.holzfa.bloom.llvm.types.ByteType
import io.holzfa.bloom.llvm.types.Type

data class StringConst(
    val value: String,
): Value {
    override val type: Type = ArrayType(ByteType, value.length)
    override fun ir(): String = "unnamed_addr constant [${value.length} x i8] c\"$value\""
}