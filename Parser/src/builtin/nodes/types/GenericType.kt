package builtin.nodes.types

import TextRange
import builtin.nodes.TypeView
import builtin.nodes.Identifier
import builtin.nodes.TypeData
import entityTree.EntityList

data class GenericType(
    val name: Identifier,
    val genericTypes: EntityList,
    override val isNullable: Boolean,
    override val pos: TextRange
): TypeData