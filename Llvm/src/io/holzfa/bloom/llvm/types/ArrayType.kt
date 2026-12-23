package io.holzfa.bloom.llvm.types

data class ArrayType(
    val type: Type,
    val count: Int,
): Type {
    override fun ir(): String = "[$count x ${type.ir()}]"
    override val initIr: String = "zeroinitializer"
}