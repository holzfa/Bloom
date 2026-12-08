package builtin.nodes.declarations

import builtin.nodes.DeclarationNode
import TextRange
import builtin.nodes.TypeNode
import builtin.nodes.*
import entityTree.EntityId

data class FunctionDeclaration(
    val modifiers: Set<Modifier>,
    val name: DeclarationName?,
    val generics: List<GenericNode>?,
    val parameters: List<Parameter>?,
    val returnType: TypeNode?,
    val body: Block?,
    override val pos: TextRange,
    override val id: EntityId
): DeclarationNode {
    override fun toString(): String =
        "fun $name" + (if (!generics.isNullOrEmpty())
            "<${generics.joinToString()}>" else "") + if (parameters != null)
            "(${parameters.joinToString()})" else ""
}