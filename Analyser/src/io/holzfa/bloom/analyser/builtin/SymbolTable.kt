package io.holzfa.bloom.analyser.builtin

import io.holzfa.bloom.parser.builtin.DeclarationView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.FunctionView

data class SymbolTable(
    val instances: MutableList<InstanceSymbol> = mutableListOf(),
    val functions: MutableList<FunctionView> = mutableListOf(),
    val operators: MutableList<FunctionView> = mutableListOf(),
    val values: MutableList<DeclarationView<*>> = mutableListOf(),
    val extensions: MutableList<DeclarationView<*>> = mutableListOf()
) {
    operator fun plusAssign(other: SymbolTable) {
        instances.addAll(other.instances)
        functions.addAll(other.functions)
        operators.addAll(other.operators)
        values.addAll(other.values)
        extensions.addAll(other.extensions)
    }

    val isEmpty: Boolean get() = instances.isEmpty() &&
            functions.isEmpty() &&
            operators.isEmpty() &&
            values.isEmpty() &&
            extensions.isEmpty()

    val count: Int get() = instances.size +
            functions.size +
            operators.size +
            values.size +
            extensions.size


    override fun toString(): String = "Symbols($count)"
}
