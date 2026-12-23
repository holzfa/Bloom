package io.holzfa.bloom.llvm.types

import io.holzfa.bloom.llvm.IrEmitter

interface Type: IrEmitter {
    val initIr: String get() = "0"
}