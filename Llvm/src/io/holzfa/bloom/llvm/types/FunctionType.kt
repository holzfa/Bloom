package io.holzfa.bloom.llvm.types

import io.holzfa.bloom.llvm.joinIr
import io.holzfa.bloom.use

data class FunctionType(
    val returnType: Type,
    val parameters: List<Type>,
    val isVarArg: Boolean
): Type {
    override fun ir(): String = "${returnType.ir()} (${parameters.joinIr()}${isVarArg.use { ", ..." } ?: ""})"
}