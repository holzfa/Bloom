package io.holzfa.bloom.llvm.types

import io.holzfa.bloom.llvm.joinIr

data class StructType(
    val memberTypes: List<Type>
): Type {
    override fun ir(): String = "{ ${memberTypes.joinIr()} }"
    override val initIr: String = "zeroinitializer"
}