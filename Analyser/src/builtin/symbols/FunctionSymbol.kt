package builtin.symbols

import TypeNode
import builtin.nodes.DeclarationName
import builtin.nodes.GenericNode
import builtin.nodes.IdentifierPath
import builtin.nodes.Parameter

class FunctionSymbol(
    val name: String,
    val generics: List<GenericNode>,
    val parameters: List<Parameter>,
    val returnType: TypeNode?,
    override val path: IdentifierPath
): Symbol