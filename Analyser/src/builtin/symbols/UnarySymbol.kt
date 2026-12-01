package builtin.symbols

import TypeNode
import builtin.nodes.BinaryOperator
import builtin.nodes.IdentifierPath


data class UnarySymbol(
    val type: TypeNode,
    override val operator: BinaryOperator,
    override val path: IdentifierPath
): OperatorSymbol