package builtin.nodes.types

import TextRange
import builtin.nodes.TypeData
import builtin.nodes.TypeView
import entityTree.EntityId
import entityTree.EntityList

data class LambdaType(
    val parameters: EntityList,
    val returnType: EntityId,
    override val isNullable: Boolean,
    override val pos: TextRange
): TypeData