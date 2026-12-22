package io.holzfa.bloom.entityTree

@Suppress("UNCHECKED_CAST")
class EntityTreeBuilder(val deduplicationEnabled: Boolean = false): SequentialIdGenerator() {
    private var nodes = arrayOfNulls<EntityData>(Byte.MAX_VALUE.toInt())

    fun add(data: EntityData): EntityId {
        val eIdx = nodes.indexOf(data)

        return if (deduplicationEnabled && eIdx != -1) {
            EntityId(eIdx)
        } else {
            val idx = newId()

            if (idx >= nodes.size) {
                nodes = nodes.copyOf(nodes.size * 2)
            }

            nodes[idx] = data
            EntityId(idx)
        }
    }

    fun build(root: EntityId): EntityTree =
        EntityTree(nodes.copyOf(currentId) as Array<EntityData>, root)
}
