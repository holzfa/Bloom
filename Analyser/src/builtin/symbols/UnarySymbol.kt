package builtin.symbols

import TypeNode
import builtin.nodes.BinaryOperator
import builtin.nodes.IdentifierPath
import builtin.nodes.declarations.FunctionDeclaration


data class UnarySymbol(
    val parentInstance: InstanceSymbol,
    override val node: FunctionDeclaration,
    override val operator: BinaryOperator,
    override val path: IdentifierPath
): OperatorSymbol