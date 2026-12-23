package io.holzfa.bloom.llvm.types

import io.holzfa.bloom.use

data class VectorType(
    val type: Type,
    val count: Int,
    val isScalable: Boolean,
): Type {
    override fun ir(): String = "<${isScalable.use { "vscale x " } ?: ""}$count x ${type.ir()}>"
    override val initIr: String = "zeroinitializer"
}