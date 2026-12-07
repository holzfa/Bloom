package builtin

import builtin.nodes.declarations.InstanceNode

data class InstanceSymbol(val table: SymbolTable?, val instance: InstanceNode) {
    override fun toString(): String = "instance: $table"
}