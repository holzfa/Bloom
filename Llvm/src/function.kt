package me.tomassetti.kllvm

import java.util.*

data class Label(val name: String)

interface Variable {
    fun allocCode() : String
    fun reference() : Value
}

class LocalVariable(val name: String, val type: Type) : Variable {
    override fun allocCode() = "%$name = alloca ${type.irCode}"
    override fun reference() = LocalValueRef(name, Pointer(type))
}

class BlockBuilder(val functionBuilder: FunctionBuilder, val name: String? = null) {
    private val instructions = LinkedList<Instruction>()

    fun addInstruction(instruction: Instruction) {
        instructions.add(instruction)
    }

    fun tempValue(value: Instruction): TempValue {
        val tempValue = TempValue("tmpValue${functionBuilder.tmpIndex()}", value)
        addInstruction(tempValue)
        return tempValue
    }

    val irCode: String = """|${if (name == null) "; unnamed block" else "$name:"}
                  |    ${instructions.joinToString(separator = "\n    ") { it.irCode }}
                  |""".trimMargin("|")

    fun stringConstForContent(content: String): StringConst {
        return this.functionBuilder.stringConstForContent(content)
    }

    fun addVariable(type: Type, name: String): Variable {
        return this.functionBuilder.addLocalVariable(type, name)
    }

    fun assignVariable(variable: Variable, value: Value) {
        this.addInstruction(Store(value, variable.reference()))
    }

    fun label() : Label {
        if (name == null) throw UnsupportedOperationException()
        return Label(name)
    }

    fun load(value: Value) : Value {
        val tempValue = tempValue(Load(value))
        return tempValue.reference
    }

}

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

    val irCode : String  = """|define ${returnType.irCode} @$name(${paramTypes.joinToString(separator = ", ", transform = Type::irCode)}) {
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

    fun entryBlock() = blocks.first

    fun paramReference(index: Int) : Value {
        if (index < 0 || index >= paramTypes.size) {
            throw IllegalArgumentException("Expected an index between 0 and ${paramTypes.size - 1}, found $index")
        }
        return LocalValueRef("$index", paramTypes[index])
    }
}
