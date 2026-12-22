package io.holzfa.bloom.messages

import java.io.Serializable

class Message<TPos: Serializable>(val message: String, val pos: TPos, val stage: String, val severity: Severity) {
    override fun toString(): String {
        return "[$severity] $stage: '$message' - at $pos"
    }
}

