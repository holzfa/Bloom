package entityTree

class EntityTree internal constructor(
    private val nodes: Array<EntityData>,   // non-null: no more `?` or `!!`
    val root: EntityId
) {
    val count get() = nodes.size
    operator fun get(id: EntityId): EntityData = nodes[id.number]
}