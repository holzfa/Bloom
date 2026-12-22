package io.holzfa.bloom.llvm

val String.irCode get() = "c\"${this.replace("\n", "\\0A")}\\00\""