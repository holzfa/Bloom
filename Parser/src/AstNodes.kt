interface AstNode {
    val pos: TextRange?
}
open class FileNode(val nodes: List<DeclarationNode>, override val pos: TextRange): AstNode

interface DeclarationNode: AstNode
interface StatementNode: AstNode
interface ExpressionNode: AstNode
interface TypeNode: AstNode {
    val isNullable: Boolean
}

data class ErrorDeclaration(override val pos: TextRange): DeclarationNode
data class ErrorStatement(override val pos: TextRange): StatementNode
data class ErrorExpression(override val pos: TextRange): ExpressionNode
data class ErrorType(override val isNullable: Boolean = false, override val pos: TextRange): TypeNode
data class ErrorFile(override val pos: TextRange): FileNode(listOf(), pos)


