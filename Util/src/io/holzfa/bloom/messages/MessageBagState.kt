package io.holzfa.bloom.messages

import io.holzfa.bloom.RollbackState
import java.io.Serializable

data class MessageBagState(val messages: MutableList<Message<Serializable>>): RollbackState