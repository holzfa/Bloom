import entityTree.EntityId
import entityTree.EntityTree
import entityTree.EntityTreeBuilder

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