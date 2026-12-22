package io.holzfa.bloom.entityTree

@Suppress("UNCHECKED_CAST")
abstract class EntityView<T: EntityData>(
    val id: EntityId,
    protected val tree: EntityTree
) {
    protected val data: T get() = tree[id] as T
}