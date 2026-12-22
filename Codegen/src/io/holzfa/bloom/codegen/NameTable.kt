package io.holzfa.bloom.codegen

import io.holzfa.bloom.entityTree.EntityId

data class NameTable(private val names: MutableMap<EntityId, String> = mutableMapOf()) {
    fun add(entityId: EntityId, name: String): NameTable {
        names[entityId] = name
        return this
    }

    operator fun get(entityId: EntityId): String? = names[entityId]
}