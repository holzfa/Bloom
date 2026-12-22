package io.holzfa.bloom.llvm.values

import io.holzfa.bloom.llvm.types.I8Type
import io.holzfa.bloom.llvm.types.Pointer

class StringReference(val stringConst: StringConst) : Value {
    override val type get() = Pointer(I8Type)

    override val irCode get() = "@${stringConst.id}"
}