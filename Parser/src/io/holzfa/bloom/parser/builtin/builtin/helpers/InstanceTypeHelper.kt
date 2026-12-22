package io.holzfa.bloom.parser.builtin.builtin.helpers

import io.holzfa.bloom.parser.builtin.ParserReader
import io.holzfa.bloom.parser.builtin.builtin.nodes.InstanceType
import io.holzfa.bloom.lexer.builtin.tokentypes.KeywordTokenType

fun parseInstanceType(reader: ParserReader): InstanceType? {
    if (reader.hope(KeywordTokenType.Struct) != null) return InstanceType.Struct
    if (reader.hope(KeywordTokenType.Class) != null) return InstanceType.Class
    if (reader.hope(KeywordTokenType.Object) != null) return InstanceType.Object
    if (reader.hope(KeywordTokenType.Trait) != null) return InstanceType.Trait
    if (reader.hope(KeywordTokenType.Enum) != null) return InstanceType.Enum

    return null
}