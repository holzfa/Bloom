package io.holzfa.bloom.analyser.builtin

import io.holzfa.bloom.parser.builtin.builtin.nodes.IdentifierPath

class ModuleTable {
    private val map: MutableMap<IdentifierPath, SymbolTable> = mutableMapOf()
    val modules get() = map as Map<IdentifierPath, SymbolTable>

    fun add(key: IdentifierPath, table: SymbolTable) {
        if (map[key] != null) {
            map[key]!! += table
        } else {
            map[key] = table
        }
    }

    operator fun set(key: IdentifierPath, table: SymbolTable) = add(key, table)
}