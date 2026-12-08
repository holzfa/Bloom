package builtin.nodes

import TextRange
import entityTree.EntityId

data class PropertyAccessor(
    val body: Block?,
    override val pos: TextRange,
    override val id: EntityId
): AstNode