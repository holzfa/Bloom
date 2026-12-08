package builtin.nodes

import TextRange
import entityTree.EntityId

interface DeclarationName: AstNode

data class ScalarName(
    val text: String,
    override val pos: TextRange,
    override val id: EntityId
) : DeclarationName {
    override fun toString(): String = text
}

data class ExtensionName(
    val type: TypeNode,
    val extension: DeclarationName?,
    override val pos: TextRange,
    override val id: EntityId
) : DeclarationName {
    override fun toString(): String = type.toString()
}

data class OperatorName(
    val op: BinaryOperator,
    override val pos: TextRange,
    override val id: EntityId
) : DeclarationName {
    override fun toString(): String = op.toString()
}
