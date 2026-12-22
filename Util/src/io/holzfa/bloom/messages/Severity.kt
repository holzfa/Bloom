package io.holzfa.bloom.messages

enum class Severity {
    Info,
    Warning,
    Error;

    override fun toString(): String {
        return when(this) {
            Info -> "INFO "
            Warning -> "WARN "
            Error -> "ERROR"
        }
    }
}