package builtin.symbols

import TypeNode
import builtin.nodes.DeclarationName
import builtin.nodes.GenericNode
import builtin.nodes.Identifier
import builtin.nodes.IdentifierPath
import builtin.nodes.ImplementationNode
import builtin.nodes.Modifier
import builtin.nodes.Parameter
import builtin.nodes.declarations.ClassDeclaration
import builtin.nodes.declarations.FunctionDeclaration

data class ClassSymbol(
    val modifiers: Set<Modifier>,
    val name: String,
    val generics: List<GenericNode>,
    val parameters: List<Parameter>,
    val bases: List<ImplementationNode>,
    override val symbols: SymbolTable,
    override val node: ClassDeclaration,
    override val path: IdentifierPath
): InstanceSymbol