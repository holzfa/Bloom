package io.holzfa.bloom.parser.builtin.builtin.helpers

import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.builtin.nodes.GenericData
import io.holzfa.bloom.parser.builtin.builtin.nodes.InstanceConstraintData
import io.holzfa.bloom.parser.builtin.builtin.nodes.TypeConstraintData
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.lexer.builtin.tokentypes.VuraTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityList
import io.holzfa.bloom.entityTree.EntityTreeBuilder

fun parseGenericDeclaration(reader: ParserReader, builder: EntityTreeBuilder): EntityList? {
    if (reader.hope(SymbolTokenType.LessThan) == null) return null

    val parseConstraint: () -> EntityId? = {
        val start = reader.currentPos

        val instance = parseInstanceType(reader)
        if (instance != null) {
            builder.add(InstanceConstraintData(instance, reader.range(start)))
        } else {
            val type = parseType(reader, builder)
            if (type != null) builder.add(TypeConstraintData(type, reader.range(start)))
            else null
        }
    }

    val nodes = mutableListOf<EntityId>()
    while (!reader.isAtEnd && reader.hope(SymbolTokenType.GreaterThan) == null) {
        val pos = reader.currentPos
        val name = parseString(reader) ?: break
        val constraints = mutableListOf<EntityId>()

        if (reader.hope(SymbolTokenType.ParenthesisOpen) == null) {
            while (!reader.isAtEnd && reader.hope(SymbolTokenType.ParenthesisClose) != null) {
                val const = parseConstraint()
                if (const != null) constraints.add(const)
            }
        } else {
            val const = parseConstraint()
            if (const != null) constraints.add(const)
        }
        nodes.add(builder.add(GenericData(name, constraints, reader.range(pos))))

        if (reader.peek(1).type == VuraTokenType.Identifier) {
            reader.expect(SymbolTokenType.Comma)
        } else {
            reader.hope(SymbolTokenType.Comma)
        }
    }

    return if (nodes.isEmpty()) null else nodes
}