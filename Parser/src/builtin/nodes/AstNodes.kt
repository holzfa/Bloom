package builtin.nodes

import TextRange
import entityTree.EntityData
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree
import entityTree.EntityView
import kotlin.collections.listOf

interface AstData: EntityData {
    val pos: TextRange
}
interface AstView<TData: AstData>: EntityView<TData> {
    val pos get() = data.pos
}

open class FileData(
    val declarationIds: EntityList,
    override val pos: TextRange
): AstData
class FileView(override val id: EntityId, override val tree: EntityTree): AstView<FileData> {


    override val data: FileData
        get() = tree[id] as FileData

    val declarations: List<AstData> get() = data.declarationIds.map { tree[it] as AstData }
}

interface DeclarationData: AstData
interface DeclarationView<TData: DeclarationData>: AstView<TData>

interface StatementData: AstData
interface StatementView<TData: StatementData>: AstView<TData>

interface ExpressionData: AstData
interface ExpressionView<TData: ExpressionData>: AstView<TData>

interface TypeData: AstData {
    val isNullable: Boolean
}
interface TypeView<TData: TypeData>: AstView<TData>

data class ErrorType(override val pos: TextRange, override val isNullable: Boolean = false): TypeData
data class ErrorFile(override val pos: TextRange): FileData(listOf(), pos)