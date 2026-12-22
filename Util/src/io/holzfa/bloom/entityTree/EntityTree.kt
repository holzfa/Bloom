package io.holzfa.bloom.entityTree

class EntityTree internal constructor(
    val nodes: Array<EntityData>,
    val rootId: EntityId
): Iterable<EntityView<*>> {
    val count get() = nodes.size
    operator fun get(id: EntityId): EntityData = nodes[id.number]

    val root get() = this[rootId].view(rootId, this)

    inline fun <reified V : EntityView<*>> view(id: EntityId): V =
        this[id].view(id, this) as V


    override fun iterator(): Iterator<EntityView<*>> = EntityIterator(this)


    companion object {
        val placeHolder = EntityTree(arrayOf(), EntityId(0))
    }
}