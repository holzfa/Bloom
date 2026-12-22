package io.holzfa.bloom.parser.builtin

import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTreeBuilder

interface ParserRule {
    val parser: Parser
}


interface DeclarationRule: ParserRule {
    fun tryDeclaration(reader: ParserReader, builder: EntityTreeBuilder): EntityId?
}

interface StatementRule: ParserRule {
    fun tryStatement(reader: ParserReader, builder: EntityTreeBuilder): EntityId?
}

interface ExpressionRule: ParserRule

interface PreExpressionRule: ExpressionRule {
    fun tryExpression(reader: ParserReader, builder: EntityTreeBuilder): EntityId?
}

interface PostExpressionRule: ExpressionRule {
    fun tryExpression(reader: ParserReader, expression: EntityId, builder: EntityTreeBuilder): EntityId?
}