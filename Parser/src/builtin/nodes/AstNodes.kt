package builtin.nodes

import TextRange
import entityTree.EntityId
import entityTree.EntityNode

interface AstNode: EntityNode {
    val pos: TextRange
}
open class FileNode(val declarations: List<DeclarationNode>, override val pos: TextRange, override val id: EntityId): AstNode

interface DeclarationNode: AstNode
interface StatementNode: AstNode
interface ExpressionNode: AstNode
interface TypeNode: AstNode {
    val isNullable: Boolean
}

data class ErrorDeclaration(override val pos: TextRange, override val id: EntityId): DeclarationNode
data class ErrorStatement(override val pos: TextRange, override val id: EntityId): StatementNode
data class ErrorExpression(override val pos: TextRange, override val id: EntityId): ExpressionNode
data class ErrorType(override val pos: TextRange, override val id: EntityId, override val isNullable: Boolean = false): TypeNode
data class ErrorFile(override val pos: TextRange, override val id: EntityId): FileNode(listOf(), pos, id)


