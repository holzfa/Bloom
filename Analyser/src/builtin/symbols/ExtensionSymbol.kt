package builtin.symbols

import TypeNode
import builtin.nodes.IdentifierPath

data class ExtensionSymbol(
    val targetType: TypeNode,
    val symbol: Symbol,
    override val path: IdentifierPath,
): Symbol