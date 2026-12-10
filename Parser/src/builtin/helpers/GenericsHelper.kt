package builtin.helpers

import ParserReader
import builtin.nodes.Constraint
import builtin.nodes.GenericData
import builtin.nodes.InstanceConstraint
import builtin.nodes.TypeConstraint
import builtin.tokentypes.SymbolTokenType
import builtin.tokentypes.VuraTokenType
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTreeBuilder

fun parseGenericDeclaration(reader: ParserReader, builder: EntityTreeBuilder): EntityList? {
    if (reader.hope(SymbolTokenType.LessThan) == null) return null

    val parseConstraint: () -> EntityId? = {
        val start = reader.currentPos

        val instance = parseInstanceType(reader)
        if (instance != null) {
            builder.add(InstanceConstraint(instance, reader.range(start)))
        } else {
            val type = parseType(reader, builder)
            if (type != null) builder.add(TypeConstraint(type, reader.range(start)))
            else null
        }
    }

    val nodes = mutableListOf<EntityId>()
    while (!reader.isAtEnd && reader.hope(SymbolTokenType.GreaterThan) == null) {
        val pos = reader.currentPos
        val name = parseIdentifier(reader) ?: break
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