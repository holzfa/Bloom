package io.holzfa.bloom.llvm.values

import io.holzfa.bloom.llvm.types.PointerType
import io.holzfa.bloom.llvm.types.Type
import io.holzfa.bloom.use

data class NullConst(
    override val type: Type
): Value {
    override fun ir(): String = (type is PointerType).use { "ptr null" } ?: "null"
}