package builtin.nodes.declarations

import TextRange
import builtin.nodes.ComplexNameView
import builtin.nodes.DeclarationData
import builtin.nodes.DeclarationView
import builtin.nodes.ExpressionView
import builtin.nodes.Modifier
import builtin.nodes.PropertyAccessorView
import builtin.nodes.TypeView
import entityTree.EntityId
import entityTree.EntityTree
import entityTree.view

data class PropertyData(
    val modifiers: Set<Modifier>,
    val name: EntityId?,
    val type: EntityId?,
    val getter: EntityId?,
    val setter: EntityId?,
    val initializer: EntityId?,
    override val pos: TextRange
): DeclarationData {
    override fun view(id: EntityId, tree: EntityTree) = PropertyView(id, tree)
}
class PropertyView(id: EntityId, tree: EntityTree): DeclarationView<PropertyData>(id, tree) {
    val modifiers get() = data.modifiers
    val name get() = data.name?.let { tree.view<ComplexNameView<*>>(it) }
    val type get() = data.type?.let { tree.view<TypeView<*>>(it) }
    val getter get() = data.getter?.let { tree.view<PropertyAccessorView>(it) }
    val setter get() = data.setter?.let { tree.view<PropertyAccessorView>(it) }
    val initializer get() = data.initializer?.let { tree.view<ExpressionView<*>>(it) }
}
