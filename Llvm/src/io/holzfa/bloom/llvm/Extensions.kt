package io.holzfa.bloom.llvm

fun <T: IrEmitter> Iterable<T>.joinIr() = this.joinToString(", ") { it.ir() }

fun <T: IrEmitter> Iterable<T>.joinIr(transform: (String, T) -> String) = this.joinToString(", ") { transform(it.ir(), it) }