package io.holzfa.bloom.llvm

import io.holzfa.bloom.llvm.types.Type

class Context {
    val modules = mutableListOf<Module>()
    val types = mutableListOf<Type>()

    fun createModule(name: String): Module = Module(name, this)
}