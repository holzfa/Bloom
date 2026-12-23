package io.holzfa.bloom.llvm.builders

import io.holzfa.bloom.llvm.Block
import io.holzfa.bloom.llvm.types.FunctionType
import io.holzfa.bloom.llvm.values.FunctionValue

class FunctionBuilder internal constructor(val name: String, val type: FunctionType) {
    var counter: Long = 0
    val blocks = mutableListOf(Block(null, listOf()))


    fun setEntryBlock(block: Block) { blocks[0] = Block(null, block.instructions) }
    fun createBlock(name: String): BlockBuilder = BlockBuilder(name)
    fun addBlock(blockBuilder: BlockBuilder) { blocks.add(blockBuilder.build()) }


    fun build(): FunctionValue = FunctionValue(name, type, blocks)
}