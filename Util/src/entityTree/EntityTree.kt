package entityTree

class EntityTree : UniqueGenerator() {
    private var nodes: Array<EntityNode?> = arrayOfNulls(16)
    var root: EntityId? = null

    fun uniqueId(): EntityId = EntityId(super.newId())

    fun submitNode(node: EntityNode): EntityId {
        val idx = node.id.number
        if (idx >= nodes.size) {
            nodes = nodes.copyOf(maxOf(nodes.size * 2, idx + 1))
        }
        nodes[idx] = node
        return node.id
    }

    /** Submits the node to be the root node. Only works if the root was not set before. */
    fun submitRoot(node: EntityNode): Boolean = if (root == null) {
        root = submitNode(node)
        true
    } else false

    fun node(id: EntityId): EntityNode? = nodes.getOrNull(id.number)

    operator fun get(id: EntityId): EntityNode =
        node(id) ?: error("No node with id ${id.number}")

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || javaClass != other.javaClass) return false
        return nodes.contentEquals((other as EntityTree).nodes)
    }

    override fun hashCode(): Int = nodes.contentHashCode()

    override fun toString(): String = "EntityTree(${nodes.size})"
}