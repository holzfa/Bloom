package entityTree

class EntityTree internal constructor(
    private val nodes: Array<EntityData>,   // non-null: no more `?` or `!!`
    val rootId: EntityId
) {
    val count get() = nodes.size
    operator fun get(id: EntityId): EntityData = nodes[id.number]

    val root get() = this[rootId].view(rootId, this)
}