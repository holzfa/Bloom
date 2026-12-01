package builtin.symbols

import TypeNode
import builtin.nodes.BinaryOperator
import builtin.nodes.IdentifierPath


data class BinarySymbol(
    val originalType: TypeNode,
    val otherType: TypeNode,
    override val operator: BinaryOperator,
    override val path: IdentifierPath
): OperatorSymbol