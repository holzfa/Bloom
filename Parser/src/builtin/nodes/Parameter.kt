package builtin.nodes

import AstNode
import TextRange
import TypeNode

data class Parameter(
    val modifiers: Set<Modifier>,
    val kind: VariableModifier?,
    val name: Identifier,
    val type: TypeNode,
    override val pos: TextRange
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