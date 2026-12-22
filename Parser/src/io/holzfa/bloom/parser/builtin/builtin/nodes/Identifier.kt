package io.holzfa.bloom.parser.builtin.builtin.nodes

data class Identifier(val namespace: IdentifierPath?, val value: String) {
    override fun toString(): String = if (namespace != null) "$namespace::$value" else value

    companion object {
        val empty = Identifier(null, "")
    }
}