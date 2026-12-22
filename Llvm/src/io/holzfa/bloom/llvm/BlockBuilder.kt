package io.holzfa.bloom.llvm

import io.holzfa.bloom.llvm.instructions.*
import io.holzfa.bloom.llvm.types.Type
import io.holzfa.bloom.llvm.values.*
import io.holzfa.bloom.llvm.variables.Variable
import java.util.*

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

    val irCode: String get() = """|${if (name == null) "; unnamed block" else "$name:"}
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


