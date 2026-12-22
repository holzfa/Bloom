package io.holzfa.bloom.llvm

import io.holzfa.bloom.llvm.instructions.Instruction
import io.holzfa.bloom.llvm.values.*
import io.holzfa.bloom.llvm.types.Type
import io.holzfa.bloom.llvm.values.Value
import io.holzfa.bloom.llvm.variables.LocalVariable
import java.util.LinkedList

class FunctionBuilder(val moduleBuilder: ModuleBuilder, val name: String, val returnType: Type, val paramTypes: List<Type>) {
    private val variables = LinkedList<LocalVariable>()
    private var nextTmpIndex = 0
    private val blocks = LinkedList<BlockBuilder>()

    init {
        blocks.add(BlockBuilder(this))
    }

    fun tmpIndex() : Int {
        return nextTmpIndex++
    }

    fun addLocalVariable(type: Type, name: String) : LocalVariable {
        val variable = LocalVariable(name, type)
        variables.add(variable)
        return variable
    }

    val irCode : String get()  = """|define ${returnType.irCode} @$name(${paramTypes.joinToString(separator = ", ", transform = Type::irCode)}) {
                  |    ${variables.joinToString(separator = "\n    ") { it.allocCode() }}
                  |    ${blocks.joinToString(separator = "\n    ") { it.irCode }}
                  |}
                  |""".trimMargin("|")

    fun addInstruction(instruction: Instruction) {
        entryBlock().addInstruction(instruction)
    }

    fun stringConstForContent(content: String) : StringConst {
        return this.moduleBuilder.stringConstForContent(content)
    }

    fun createBlock(name: String): BlockBuilder {
        val block = BlockBuilder(this, name)
        blocks.add(block)
        return block
    }

    fun tempValue(value: Instruction) : TempValue {
        return entryBlock().tempValue(value)
    }

    fun entryBlock() = blocks.first()

    fun paramReference(index: Int) : Value {
        if (index < 0 || index >= paramTypes.size) {
            throw IllegalArgumentException("Expected an index between 0 and ${paramTypes.size - 1}, found $index")
        }
        return LocalValueRef("$index", paramTypes[index])
    }
}