package io.holzfa.bloom.llvm

import io.holzfa.bloom.llvm.types.Type
import java.util.LinkedList
import kotlin.collections.map

data class FunctionDeclaration(val name: String, val returnType: Type, val paramTypes: List<Type>, val varargs: Boolean = false) {
    fun signature() : String {
        val paramsAsString = LinkedList<String>()
        paramsAsString.addAll(paramTypes.map(Type::irCode))
        if (varargs) {
            paramsAsString.add("...")
        }
        return "${returnType.irCode} @$name(${paramsAsString.joinToString(", ")})"
    }

    fun ptrSignature() : String {
        val paramsAsString = LinkedList<String>()
        paramsAsString.addAll(paramTypes.map(Type::irCode))
        if (varargs) {
            paramsAsString.add("...")
        }
        return "${returnType.irCode} (${paramsAsString.joinToString(", ")})*"
    }

    fun irDeclaration() = "declare ${signature()}"
}