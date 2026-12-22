package io.holzfa.bloom.llvm.values

import io.holzfa.bloom.llvm.irCode

data class StringConst(val id: String, val content: String) {
    fun lengthInBytes() : Int {
        return content.length + 1
    }
    fun irDeclaration() : String {
        return "@$id = private unnamed_addr constant [${lengthInBytes()} x i8] ${content.irCode}"
    }
    val reference = StringReference(this)
}