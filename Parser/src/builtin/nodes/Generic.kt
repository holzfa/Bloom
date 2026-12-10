package builtin.nodes


import TextRange
import AstData
import AstView
import DeclarationData
import DeclarationView
import StatementData
import StatementView
import ExpressionData
import ExpressionView
import TypeView
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree


data class GenericData(
    val name: String,
    val constraints: EntityList,
    override val pos: TextRange
) : AstData {
    override fun view(id: EntityId, tree: EntityTree) = GenericView(id, tree)
}
class GenericView(id: EntityId, tree: EntityTree): AstView<GenericData>(id, tree) {
    val name get() = data.name
    val constraints get() = data.constraints.map { tree.view<ConstraintView<*>>(it) }
}


interface ConstraintData: AstData
abstract class ConstraintView<TData: ConstraintData>(id: EntityId, tree: EntityTree): AstView<TData>(id, tree)

data class TypeConstraintData(val typeId: EntityId, override val pos: TextRange): ConstraintData {
    override fun toString(): String = "$typeId"
    override fun view(id: EntityId, tree: EntityTree) = TypeConstraintView(id, tree)
}
class TypeConstraintView(id: EntityId, tree: EntityTree): ConstraintView<TypeConstraintData>(id, tree) {
    val type get() = tree.view<TypeView<*>>(data.typeId)
}

data class InstanceConstraintData(val instanceType: InstanceType, override val pos: TextRange): ConstraintData {
    override fun toString(): String = "$instanceType"
    override fun view(id: EntityId, tree: EntityTree) = InstanceConstraintView(id, tree)
}
class InstanceConstraintView(id: EntityId, tree: EntityTree): ConstraintView<InstanceConstraintData>(id, tree) {
    val instanceType get() = data.instanceType
}
