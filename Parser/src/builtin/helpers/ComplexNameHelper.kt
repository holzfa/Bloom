package builtin.helpers

import ParserReader
import builtin.nodes.ComplexNameData
import builtin.nodes.ExtensionNameData
import builtin.nodes.OperatorNameData
import builtin.nodes.ScalarNameData
import builtin.tokentypes.SymbolTokenType
import builtin.tokentypes.VuraTokenType
import entityTree.EntityTreeBuilder

fun parseDeclarationName(reader: ParserReader, builder: EntityTreeBuilder, allowExtension: Boolean = true): ComplexNameData? {
    val start = reader.currentPos

    if (allowExtension) {
        reader.save()
        val type = parseType(reader, builder)
        if (type != null && reader.hope(SymbolTokenType.Dot) != null) {
            // Extension
            reader.commit()
            val extension = parseDeclarationName(reader, builder, false)
            return ExtensionNameData(type, extension, reader.range(start))
        }
        reader.rollBack()
    }

    if (reader.peek().type is SymbolTokenType) {
        // Operator
        val op = parseBinaryOperator(reader) ?: return null
        return OperatorNameData(op, reader.range(start))
    }

    // Scalar
    val name = reader.hope(VuraTokenType.Identifier)?.value ?: return null
    return ScalarNameData(name, reader.range(start))
}