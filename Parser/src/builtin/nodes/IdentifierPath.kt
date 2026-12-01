package builtin.nodes

data class IdentifierPath(val parts: List<String>) {
    override fun toString(): String = parts.joinToString(".")
}
