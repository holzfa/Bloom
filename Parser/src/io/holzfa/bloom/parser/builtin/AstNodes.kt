package io.holzfa.bloom.parser.builtin

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.entityTree.EntityData
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityList
import io.holzfa.bloom.entityTree.EntityTree
import io.holzfa.bloom.entityTree.EntityView

import kotlin.collections.listOf

interface AstData: EntityData {
    val pos: TextRange
}
abstract class AstView<TData: AstData>(id: EntityId, tree: EntityTree): EntityView<TData>(id, tree) {
    val pos get() = data.pos
}

open class FileData(
    val declarationIds: EntityList,
    override val pos: TextRange
): AstData {
    override fun view(id: EntityId, tree: EntityTree) = FileView(id, tree)
}
class FileView(id: EntityId, tree: EntityTree): AstView<FileData>(id, tree) {
    val declarations get() = data.declarationIds.map { tree.view<DeclarationView<*>>(it) }
}

interface DeclarationData: AstData
abstract class DeclarationView<TData: DeclarationData>(id: EntityId, tree: EntityTree): AstView<TData>(id, tree)

interface StatementData: AstData
abstract class StatementView<TData: StatementData>(id: EntityId, tree: EntityTree): AstView<TData>(id, tree)

interface ExpressionData: AstData
abstract class ExpressionView<TData: ExpressionData>(id: EntityId, tree: EntityTree): AstView<TData>(id, tree)

interface TypeData: AstData {
    val isNullable: Boolean
}
abstract class TypeView<TData: TypeData>(id: EntityId, tree: EntityTree): AstView<TData>(id, tree){
    val isNullable get() = data.isNullable
}

data class ErrorTypeData(override val pos: TextRange, override val isNullable: Boolean = false): TypeData {
    override fun view(id: EntityId, tree: EntityTree) = ErrorTypeView(id, tree)
}
class ErrorTypeView(id: EntityId, tree: EntityTree): TypeView<ErrorTypeData>(id, tree)
data class ErrorFileData(override val pos: TextRange): FileData(listOf(), pos)
