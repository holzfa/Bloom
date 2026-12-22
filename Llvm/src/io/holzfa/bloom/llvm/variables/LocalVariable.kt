package io.holzfa.bloom.llvm.variables

import io.holzfa.bloom.llvm.types.Pointer
import io.holzfa.bloom.llvm.types.Type
import io.holzfa.bloom.llvm.values.LocalValueRef

class LocalVariable(val name: String, val type: Type) : Variable {
    override fun allocCode() = "%$name = alloca ${type.irCode}"
    override fun reference() = LocalValueRef(name, Pointer(type))
}