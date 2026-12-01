package builtin.symbols

import DeclarationNode
import builtin.nodes.BinaryOperator
import builtin.nodes.IdentifierPath

interface Symbol {
    val path: IdentifierPath
    val node: DeclarationNode
}

interface InstanceSymbol: Symbol {
    val symbols: SymbolTable?
}

interface OperatorSymbol: Symbol {
    val operator: BinaryOperator
}

interface ValueSymbol: Symbol