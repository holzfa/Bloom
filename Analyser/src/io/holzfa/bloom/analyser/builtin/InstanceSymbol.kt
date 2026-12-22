package io.holzfa.bloom.analyser.builtin

import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.InstanceView

data class InstanceSymbol(val table: SymbolTable?, val instance: InstanceView<*>) {
    override fun toString(): String = "instance: $table"
}