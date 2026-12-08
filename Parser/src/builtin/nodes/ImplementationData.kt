package builtin.nodes

import TextRange
import entityTree.EntityId
import entityTree.EntityList

data class ImplementationData(
    val type: EntityId,
    val parameters: EntityList?,
    override val pos: TextRange
): AstData