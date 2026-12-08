package builtin

import builtin.nodes.DeclarationNode
import builtin.nodes.declarations.FunctionDeclaration

data class SymbolTable(
    val instances: MutableList<InstanceSymbol> = mutableListOf(),
    val functions: MutableList<FunctionDeclaration> = mutableListOf(),
    val operators: MutableList<FunctionDeclaration> = mutableListOf(),
    val values: MutableList<DeclarationNode> = mutableListOf(),
    val extensions: MutableList<DeclarationNode> = mutableListOf()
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
