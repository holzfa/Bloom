package builtin.nodes.types

import TextRange
import builtin.nodes.TypeNode
import builtin.nodes.Identifier
import entityTree.EntityId

data class GenericType(
    val name: Identifier,
    val genericTypes: List<TypeNode>,
    override val isNullable: Boolean,
    override val pos: TextRange,
    override val id: EntityId
): TypeNode {
    override fun toString(): String = "$name<${genericTypes.joinToString()}>"
}