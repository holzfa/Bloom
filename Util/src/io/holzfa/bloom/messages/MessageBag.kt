package io.holzfa.bloom.messages

import io.holzfa.bloom.rollback.Rollback
import java.io.Serializable
import java.util.*



class MessageBag: Rollback<MessageBagState> {
    var state = MessageBagState(mutableListOf())

    val anyErrors
        get() = state.messages.any { it.severity == Severity.Error }
    val anyWarnings
        get() = state.messages.any { it.severity == Severity.Warning }

    fun add(message: Message<Serializable>) {
        state.messages.add(message)
    }

    override val states: Stack<MessageBagState> = Stack()
    override fun save() {
        states.add(MessageBagState(state.messages.toMutableList()))
    }
    override fun rollBack() {
        state = states.pop()
    }

    override fun commit() {
        states.pop()
    }

    companion object {
        val bin = MessageBag()
    }
}