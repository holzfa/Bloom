package builtin.symbols

import TypeNode
import builtin.nodes.DeclarationName
import builtin.nodes.GenericNode
import builtin.nodes.IdentifierPath
import builtin.nodes.Parameter
import builtin.nodes.declarations.FunctionDeclaration

data class FunctionSymbol(
    val name: String,
    val generics: List<GenericNode>,
    val parameters: List<Parameter>,
    val returnType: TypeNode?,
    override val node: FunctionDeclaration,
    override val path: IdentifierPath
): Symbol