package builtin.nodes.types

import TextRange
import builtin.nodes.TypeNode
import entityTree.EntityId

data class LambdaType(
    val parameters: List<TypeNode>,
    val returnType: TypeNode,
    override val isNullable: Boolean,
    override val pos: TextRange,
    override val id: EntityId
): TypeNode {
    override fun toString(): String = "(${parameters.joinToString()}) -> $returnType"
}