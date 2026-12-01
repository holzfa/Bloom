package builtin.symbols

import builtin.nodes.BinaryOperator
import builtin.nodes.IdentifierPath

interface Symbol {
    val path: IdentifierPath
}

interface InstanceSymbol: Symbol {
    val symbols: SymbolTable?
}

interface OperatorSymbol: Symbol {
    val operator: BinaryOperator
}

interface ValueSymbol: Symbol