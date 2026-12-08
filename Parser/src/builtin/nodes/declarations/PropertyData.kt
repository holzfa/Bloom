package builtin.nodes.declarations

import TextRange
import builtin.nodes.ComplexNameData
import builtin.nodes.DeclarationData
import builtin.nodes.DeclarationView
import builtin.nodes.ExpressionData
import builtin.nodes.Modifier
import builtin.nodes.PropertyAccessorData
import builtin.nodes.TypeData
import entityTree.EntityId
import entityTree.EntityTree

data class PropertyData(
    val modifiers: Set<Modifier>,
    val name: ComplexNameData?,
    val type: EntityId?,
    val getter: EntityId?,
    val setter: EntityId?,
    val initializer: EntityId?,
    override val pos: TextRange
): DeclarationData
class PropertyView(override val id: EntityId, override val tree: EntityTree): DeclarationView<PropertyData> {
    val modifiers get() = data.modifiers
    val name get() = data.name
    val type get() = data.type?.let { tree[it] as TypeData }
    val getter get() = data.getter?.let { tree[it] as PropertyAccessorData }
    val setter get() = data.setter?.let { tree[it] as PropertyAccessorData }
    val initializer get() = data.initializer?.let { tree[it] as ExpressionData }
}