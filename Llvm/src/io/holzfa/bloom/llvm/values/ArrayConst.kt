package io.holzfa.bloom.llvm.values

import io.holzfa.bloom.llvm.joinIr
import io.holzfa.bloom.llvm.types.ArrayType
import io.holzfa.bloom.llvm.types.Type

data class ArrayConst(
    val elementType: Type,
    val values: List<Value>
): Value {
    override val type: Type = ArrayType(elementType, values.size)
    override fun ir(): String = "unnamed_addr constant [${values.size} x $elementType] [${values.joinIr { it, _ -> "$elementType $it" }}]"
}