package io.holzfa.bloom.parser.builtin.builtin.nodes

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.AstData
import io.holzfa.bloom.parser.builtin.AstView
import io.holzfa.bloom.parser.builtin.TypeView
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityTree


interface ComplexNameData: AstData
abstract class ComplexNameView<TData: ComplexNameData>(id: EntityId, tree: EntityTree): AstView<TData>(id, tree)

data class ScalarNameData(
    val name: String,
    override val pos: TextRange
) : ComplexNameData {
    override fun view(id: EntityId, tree: EntityTree) = ScalarNameView(id, tree)
}
class ScalarNameView(id: EntityId, tree: EntityTree): ComplexNameView<ScalarNameData>(id, tree) {
    val text get() = data.name
}

data class ExtensionNameData(
    val type: EntityId,
    val extension: EntityId?,
    override val pos: TextRange
) : ComplexNameData {
    override fun view(id: EntityId, tree: EntityTree) = ExtensionNameView(id, tree)
}
class ExtensionNameView(id: EntityId, tree: EntityTree): ComplexNameView<ExtensionNameData>(id, tree) {
    val type get() = tree.view<TypeView<*>>(data.type)
    val extension get() = data.extension?.let { tree.view<ComplexNameView<*>>(it) }
}


data class OperatorNameData(
    val op: BinaryOperator,
    override val pos: TextRange
) : ComplexNameData {
    override fun view(id: EntityId, tree: EntityTree) = OperatorNameView(id, tree)
}
class OperatorNameView(id: EntityId, tree: EntityTree): ComplexNameView<OperatorNameData>(id, tree) {
    val op get() = data.op
}
