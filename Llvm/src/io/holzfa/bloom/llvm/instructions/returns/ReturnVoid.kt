package io.holzfa.bloom.llvm.instructions.returns

import io.holzfa.bloom.llvm.types.VoidType
import io.holzfa.bloom.llvm.instructions.Instruction

class ReturnVoid : Instruction {
    override val irCode get() = "ret void"

    override val type get() = VoidType
}
