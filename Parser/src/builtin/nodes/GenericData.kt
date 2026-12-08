package builtin.nodes

import TextRange
import entityTree.EntityId
import entityTree.EntityTree

data class GenericData(
    val name: Identifier,
    val constraints: List<Constraint>,
    override val pos: TextRange
) : AstData
class GenericView(override val id: EntityId, override val tree: EntityTree): AstView<GenericData> {
    val name get() = data.name
    val constraints get() = data.constraints
}


interface Constraint: AstData
data class TypeConstraint(val typeId: EntityId, override val pos: TextRange): Constraint {
    override fun toString(): String = "$typeId"
}
data class InstanceConstraint(val instanceType: InstanceType, override val pos: TextRange): Constraint {
    override fun toString(): String = "$instanceType"
}
