package entityTree

@Suppress("UNCHECKED_CAST")
interface EntityView<T: EntityData> {
    val id: EntityId
    val tree: EntityTree
    val data: T get() = tree[id] as T
}