package io.holzfa.bloom.llvm.instructions.math.conversions

import io.holzfa.bloom.llvm.types.Type
import io.holzfa.bloom.llvm.values.Value
import io.holzfa.bloom.llvm.instructions.Instruction

class ConversionUnsignedIntToFloat(val value: Value, val targetType: Type) : Instruction {
    override val irCode get() = "uitofp ${value.type.irCode} ${value.irCode} to ${targetType.irCode}"

    override val type get() = targetType
}