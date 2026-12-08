package builtin.nodes

import TextRange
import entityTree.EntityId
import entityTree.EntityTree

interface ComplexNameData: AstData

data class ScalarNameData(
    val text: String,
    override val pos: TextRange
) : ComplexNameData
class ScalarNameView(override val id: EntityId, override val tree: EntityTree): AstView<ScalarNameData> {
    val text get() = data.text
}

data class ExtensionNameData(
    val type: EntityId,
    val extension: EntityId?,
    override val pos: TextRange
) : ComplexNameData
class ExtensionNameView(override val id: EntityId, override val tree: EntityTree): AstView<ExtensionNameData> {
    val type get() = tree[data.type] as TypeData
    val extension get() = if (data.extension != null) ExtensionNameView(data.extension!!, tree)
    else null
}


data class OperatorNameData(
    val op: BinaryOperator,
    override val pos: TextRange
) : ComplexNameData
class OperatorNameView(override val id: EntityId, override val tree: EntityTree): AstView<OperatorNameData> {
    val op get() = data.op
}
