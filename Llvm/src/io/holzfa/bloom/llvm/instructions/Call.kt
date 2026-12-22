package io.holzfa.bloom.llvm.instructions

import io.holzfa.bloom.llvm.types.Type
import io.holzfa.bloom.llvm.values.Value
import java.util.LinkedList

class Call(val returnType: Type, val name: String, vararg params: Value) : Instruction {
    private val _params = LinkedList<Value>()
    init {
        params.forEach { _params.add(it) }
    }
    override val irCode get(): String {
        return "call ${returnType.irCode} @$name(${_params.joinToString(", ") { "${it.type.irCode} ${it.irCode}" }})"
    }
    override val type get() = returnType
}