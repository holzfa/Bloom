package io.holzfa.bloom.entityTree

interface EntityData {
    fun view(id: EntityId, tree: EntityTree): EntityView<out EntityData>? {
        return null
    }
}