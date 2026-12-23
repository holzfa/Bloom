package io.holzfa.bloom.llvm.values

import io.holzfa.bloom.llvm.Block
import io.holzfa.bloom.llvm.IrEmitter
import io.holzfa.bloom.llvm.types.FunctionType

data class FunctionValue(
    val name: String,
    override val type: FunctionType,
    val blocks: List<Block> // ToDo: Use actual blocks here
): Value {
    override fun ir(): String = with(StringBuilder()) {
        append("define ${type.returnType.ir()} $name() {\n")
        append(blocks.joinToString("\n\n") { it.ir() })
        append("\n}")

        return@with toString()
    }
}