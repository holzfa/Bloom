package io.holzfa.bloom.llvm.instructions

import io.holzfa.bloom.llvm.types.Pointer
import io.holzfa.bloom.llvm.types.Type
import io.holzfa.bloom.llvm.values.Value

class GetElementPtr(val elementType: Type, val pointer: Value, val index: Value) : Instruction {
    override val irCode get() = "getelementptr inbounds ${elementType.irCode}, ${pointer.type.irCode} ${pointer.irCode}, i64 ${index.irCode}"
    override val type get() = Pointer(elementType)
}