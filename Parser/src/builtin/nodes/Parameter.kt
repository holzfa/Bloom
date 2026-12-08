package builtin.nodes

import TextRange
import entityTree.EntityId

data class Parameter(
    val modifiers: Set<Modifier>,
    val kind: VariableModifier?,
    val name: Identifier,
    val type: TypeNode,
    override val pos: TextRange,
    override val id: EntityId
): AstNode {
    override fun toString(): String {
        val result = StringBuilder()

        if (modifiers.isNotEmpty()) result.append(modifiers.joinToString(separator = " ", postfix = " "))
        if (kind != null) result.append("$kind ")
        result.append(name)
        result.append(": $type")

        return result.toString()
    }
}