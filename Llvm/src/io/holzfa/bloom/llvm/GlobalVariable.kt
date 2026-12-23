package io.holzfa.bloom.llvm

import io.holzfa.bloom.llvm.types.Type
import io.holzfa.bloom.llvm.values.Value
import io.holzfa.bloom.notNull
import io.holzfa.bloom.use

data class GlobalVariable(val name: String, val type: Type, val value: Value? = null, val isConstant: Boolean = true): IrEmitter {
    override fun ir(): String = "@$name = ${isConstant.use { "constant" } ?: "global"} ${type.ir()} ${value.notNull { it.ir() } ?: type.initIr}"
}