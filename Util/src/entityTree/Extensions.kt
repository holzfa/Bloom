package entityTree

inline fun <reified V : EntityView<*>> EntityTree.view(id: EntityId): V =
    this[id].view(id, this) as V