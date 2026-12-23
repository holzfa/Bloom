package io.holzfa.bloom

val String.Companion.empty get() = ""

fun <T: Any, R: Any> T?.notNull(block: (T) -> R): R? {
    return if (this != null) block(this) else null
}

fun <R: Any> Boolean.use(block: () -> R): R? {
    return if (this) block() else null
}