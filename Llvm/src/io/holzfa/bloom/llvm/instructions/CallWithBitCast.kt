package io.holzfa.bloom.llvm.instructions

import io.holzfa.bloom.llvm.FunctionDeclaration
import io.holzfa.bloom.llvm.values.Value
import java.util.LinkedList

class CallWithBitCast(val declaration: FunctionDeclaration, vararg params: Value) : Instruction {
    private val _params = LinkedList<Value>()
    init {
        params.forEach { _params.add(it) }
    }
    override val irCode get(): String {
        val argTypesStrings = LinkedList<String>()
        _params.forEach { argTypesStrings.add(it.type.irCode) }
        if (declaration.varargs) {
            argTypesStrings.add("...")
        }
        val adaptedSignature = "${declaration.returnType.irCode} (${argTypesStrings.joinToString(separator = ", ")})"
        val paramsStr = _params.joinToString(", ") { "${it.type.irCode} ${it.irCode}" }
        return "call $adaptedSignature bitcast (${declaration.ptrSignature()} @${declaration.name} to $adaptedSignature*)($paramsStr)"
    }
    override val type get() = declaration.returnType
}