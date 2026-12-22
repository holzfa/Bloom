package io.holzfa.bloom.parser.builtin.builtin.nodes.types

import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.TypeData
import io.holzfa.bloom.parser.builtin.TypeView
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityList
import io.holzfa.bloom.entityTree.EntityTree


data class LambdaTypeData(
    val parameters: EntityList,
    val returnType: EntityId,
    override val isNullable: Boolean,
    override val pos: TextRange
): TypeData {
    override fun view(id: EntityId, tree: EntityTree) = LambdaTypeView(id, tree)
}
class LambdaTypeView(id: EntityId, tree: EntityTree): TypeView<LambdaTypeData>(id, tree) {
    val parameters get() = data.parameters.map { tree.view<TypeView<*>>(it) }
    val returnType get() = tree.view<TypeView<*>>(data.returnType)
}
