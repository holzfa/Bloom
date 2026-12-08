package entityTree

@Suppress("UNCHECKED_CAST")
class EntityTreeBuilder: SequentialIdGenerator() {
    private var nodes = arrayOfNulls<EntityData>(Byte.MAX_VALUE.toInt())

    fun add(data: EntityData): EntityId {
        val idx = newId()

        if (idx >= nodes.size) {
            nodes = nodes.copyOf(nodes.size * 2)
        }
        nodes[idx] = data

        return EntityId(idx)
    }

    fun build(root: EntityId): EntityTree =
        EntityTree(nodes.copyOf(currentId) as Array<EntityData>, root)
}
