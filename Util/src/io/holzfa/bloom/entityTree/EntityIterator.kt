package io.holzfa.bloom.entityTree

open class EntityIterator(protected val tree: EntityTree): Iterator<EntityView<*>> {
    var currentId = 0
        protected set

    override fun hasNext(): Boolean = currentId < tree.count
    override fun next(): EntityView<*> = tree.nodes[currentId++] as EntityView<*>
}