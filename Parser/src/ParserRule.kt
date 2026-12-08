import builtin.nodes.DeclarationNode
import builtin.nodes.ExpressionNode
import builtin.nodes.StatementNode
import entityTree.EntityTree

interface ParserRule {
    val parser: Parser
}


interface DeclarationRule: ParserRule {
    fun tryDeclaration(reader: ParserReader, tree: EntityTree): DeclarationNode?
}

interface StatementRule: ParserRule {
    fun tryStatement(reader: ParserReader, tree: EntityTree): StatementNode?
}

interface ExpressionRule: ParserRule

interface PreExpressionRule: ExpressionRule {
    fun tryExpression(reader: ParserReader, tree: EntityTree): ExpressionNode?
}

interface PostExpressionRule: ExpressionRule {
    fun tryExpression(reader: ParserReader, expression: ExpressionNode, tree: EntityTree): ExpressionNode?
}