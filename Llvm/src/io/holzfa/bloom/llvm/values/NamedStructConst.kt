package io.holzfa.bloom.llvm.values

import io.holzfa.bloom.llvm.joinIr
import io.holzfa.bloom.llvm.types.NamedStructType

data class NamedStructConst(
    override val type: NamedStructType,
    val values: List<Value>
): Value {
    override fun ir(): String = "constant ${type.ir()} { ${values.joinIr { it, v -> "${v.type} $it" }} }"
}