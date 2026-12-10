package builtin.nodes

import TextRange
import entityTree.EntityId
import entityTree.EntityList
import entityTree.EntityTree
import entityTree.view

data class GenericData(
    val name: Identifier,
    val constraints: EntityList,
    override val pos: TextRange
) : AstData {
    override fun view(id: EntityId, tree: EntityTree) = GenericView(id, tree)
}
class GenericView(id: EntityId, tree: EntityTree): AstView<GenericData>(id, tree) {
    val name get() = data.name
    val constraints get() = data.constraints.map { tree.view<ConstraintView<*>>(it) }
}


interface Constraint: AstData
abstract class ConstraintView<TData: Constraint>(id: EntityId, tree: EntityTree): AstView<TData>(id, tree)

data class TypeConstraint(val typeId: EntityId, override val pos: TextRange): Constraint {
    override fun toString(): String = "$typeId"
    override fun view(id: EntityId, tree: EntityTree) = TypeConstraintView(id, tree)
}
class TypeConstraintView(id: EntityId, tree: EntityTree): ConstraintView<TypeConstraint>(id, tree) {
    val type get() = tree.view<TypeView<*>>(data.typeId)
}

data class InstanceConstraint(val instanceType: InstanceType, override val pos: TextRange): Constraint {
    override fun toString(): String = "$instanceType"
    override fun view(id: EntityId, tree: EntityTree) = InstanceConstraintView(id, tree)
}
class InstanceConstraintView(id: EntityId, tree: EntityTree): ConstraintView<InstanceConstraint>(id, tree) {
    val instanceType get() = data.instanceType
}
