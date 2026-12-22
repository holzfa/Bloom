package io.holzfa.bloom.lexer.builtin.tokentypes

import io.holzfa.bloom.lexer.TokenType

enum class KeywordTokenType: TokenType {
    Null,
    It,
    Self,
    Base,

    Val,
    Var,
    Const,

    Public,
    Internal,
    Protected,
    Private,

    Weak,
    Extern,

    Open,
    Abstract,
    Impl,

    Struct,
    Class,
    Object,
    Trait,
    Enum,
    Extensions,
    Function,
    Constructor,

    If,
    Else,
    Match,
    While,
    For,
    In,
    Break,
    Continue,
    Return,

    Module,
    Import,
    From,

    Get,
    Set,
    Property,

    Is,
    As,
    True,
    False
}

val keywords: Map<String, TokenType> = mapOf(
    Pair("null", KeywordTokenType.Null),
    Pair("it", KeywordTokenType.It),
    Pair("self", KeywordTokenType.Self),
    Pair("base", KeywordTokenType.Base),

    Pair("val", KeywordTokenType.Val),
    Pair("var", KeywordTokenType.Var),
    Pair("const", KeywordTokenType.Const),

    Pair("public", KeywordTokenType.Public),
    Pair("internal", KeywordTokenType.Internal),
    Pair("protected", KeywordTokenType.Protected),
    Pair("private", KeywordTokenType.Private),

    Pair("weak", KeywordTokenType.Weak),
    Pair("extern", KeywordTokenType.Extern),

    Pair("open", KeywordTokenType.Open),
    Pair("abstract", KeywordTokenType.Abstract),
    Pair("impl", KeywordTokenType.Impl),

    Pair("struct", KeywordTokenType.Struct),
    Pair("class", KeywordTokenType.Class),
    Pair("object", KeywordTokenType.Object),
    Pair("trait", KeywordTokenType.Trait),
    Pair("enum", KeywordTokenType.Enum),
    Pair("extensions", KeywordTokenType.Extensions),
    Pair("fun", KeywordTokenType.Function),
    Pair("constructor", KeywordTokenType.Constructor),

    Pair("if", KeywordTokenType.If),
    Pair("else", KeywordTokenType.Else),
    Pair("match", KeywordTokenType.Match),
    Pair("while", KeywordTokenType.While),
    Pair("for", KeywordTokenType.For),
    Pair("in", KeywordTokenType.In),
    Pair("break", KeywordTokenType.Break),
    Pair("continue", KeywordTokenType.Continue),
    Pair("return", KeywordTokenType.Return),

    Pair("module", KeywordTokenType.Module),
    Pair("import", KeywordTokenType.Import),
    Pair("from", KeywordTokenType.From),

    Pair("get", KeywordTokenType.Get),
    Pair("set", KeywordTokenType.Set),
    Pair("prop", KeywordTokenType.Property),

    Pair("is", KeywordTokenType.Is),
    Pair("as", KeywordTokenType.As),
    Pair("true", KeywordTokenType.True),
    Pair("false", KeywordTokenType.False),
)