package io.holzfa.bloom.parser.builtin.builtin.helpers

import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.builtin.nodes.ExtensionNameData
import io.holzfa.bloom.parser.builtin.builtin.nodes.OperatorNameData
import io.holzfa.bloom.parser.builtin.builtin.nodes.ScalarNameData
import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.lexer.builtin.tokentypes.VuraTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

fun parseDeclarationName(reader: ParserReader, builder: EntityTreeBuilder, allowExtension: Boolean = true): EntityId? {
    val start = reader.currentPos

    if (allowExtension) {
        reader.save()
        val type = parseType(reader, builder)
        if (type != null && reader.hope(SymbolTokenType.Dot) != null) {
            // Extension
            reader.commit()
            val extension = parseDeclarationName(reader, builder, false)
            return builder.add(ExtensionNameData(type, extension, reader.range(start)))
        }
        reader.rollBack()
    }

    if (reader.peek().type is SymbolTokenType) {
        // Operator
        val op = parseBinaryOperator(reader) ?: return null
        return builder.add(OperatorNameData(op, reader.range(start)))
    }

    // Scalar
    val name = reader.hope(VuraTokenType.Identifier)?.value ?: return null
    return builder.add(ScalarNameData(name, reader.range(start)))
}