package io.holzfa.bloom.llvm.values

import io.holzfa.bloom.llvm.IrEmitter
import io.holzfa.bloom.llvm.types.Type

interface Value: IrEmitter {
    val type: Type
}