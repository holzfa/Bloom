package builtin

import builtin.nodes.declarations.InstanceData

data class InstanceSymbol(val table: SymbolTable?, val instance: InstanceData) {
    override fun toString(): String = "instance: $table"
}