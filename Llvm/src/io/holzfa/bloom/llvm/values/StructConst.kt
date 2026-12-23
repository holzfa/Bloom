package io.holzfa.bloom.llvm.values

import io.holzfa.bloom.llvm.joinIr
import io.holzfa.bloom.llvm.types.StructType
import io.holzfa.bloom.llvm.types.Type

data class StructConst(
    override val type: StructType,
    val values: List<Value>
): Value {
    override fun ir(): String = "constant ${type.ir()} { ${values.joinIr { it, v -> "${v.type} $it" }} }"
}