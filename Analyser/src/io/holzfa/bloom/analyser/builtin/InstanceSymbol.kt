package io.holzfa.bloom.analyser.builtin

import builtin.nodes.declarations.InstanceView

data class InstanceSymbol(val table: SymbolTable?, val instance: InstanceView<*>) {
    override fun toString(): String = "instance: $table"
}