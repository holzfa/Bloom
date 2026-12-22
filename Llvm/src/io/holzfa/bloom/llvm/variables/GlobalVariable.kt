package io.holzfa.bloom.llvm.variables

import io.holzfa.bloom.llvm.values.GlobalValueRef
import io.holzfa.bloom.llvm.types.Type

data class GlobalVariable(val name: String, val type: Type, val value: Any) : Variable {
    fun irDeclaration() : String {
        return "@$name = global ${type.irCode} $value"
    }
    override fun reference() = GlobalValueRef(name, type)
    override fun allocCode() = "@$name = alloca ${type.irCode}"
}