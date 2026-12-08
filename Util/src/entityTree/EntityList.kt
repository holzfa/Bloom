package entityTree

data class EntityList<T: EntityNode>(
    val tree: EntityTree,
    private var nodes: MutableList<EntityId> = mutableListOf()
): Collection<T> {
    override val size: Int = nodes.size

    @Suppress("UNCHECKED_CAST")
    operator fun get(index: Int): T = tree[nodes[index]] as T

    override fun isEmpty(): Boolean = nodes.isEmpty()

    @Suppress("UNCHECKED_CAST")
    override fun contains(element: T): Boolean {
        val node = tree.getNode(element.id)
        return node != null && node as? T != null
    }

    override fun containsAll(elements: Collection<T>): Boolean = elements.all { contains(it) }
    override fun iterator(): Iterator<T> = object: AbstractIterator<T>() {
        var index = 0

        override fun computeNext() {
            index++
            if (index < nodes.size) setNext(this@EntityList[index])
            else done()
        }
    }

    override fun toString(): String = "EntityTree(${nodes.size})"
}
