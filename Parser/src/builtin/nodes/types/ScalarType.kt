package builtin.nodes.types

import TextRange
import builtin.nodes.TypeView
import builtin.nodes.Identifier
import builtin.nodes.TypeData

data class ScalarType(
    val name: Identifier,
    override val isNullable: Boolean,
    override val pos: TextRange
): TypeData