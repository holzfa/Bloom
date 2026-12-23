package io.holzfa.bloom.llvm.types

data class NamedStructType(
    val name: String,
    val memberTypes: List<Type>
): Type {
    override fun ir(): String = "%$name"
}