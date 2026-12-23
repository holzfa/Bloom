package io.holzfa.bloom.llvm

import io.holzfa.bloom.llvm.builders.FunctionBuilder
import io.holzfa.bloom.llvm.types.FunctionType
import io.holzfa.bloom.llvm.types.Type
import io.holzfa.bloom.llvm.values.FunctionValue
import io.holzfa.bloom.llvm.values.Value


class Module internal constructor(val name: String, val context: Context): IrEmitter {
    var target: String = ""
    var dataLayout: String = ""
    val functions: MutableList<FunctionValue> = mutableListOf()
    val globals: MutableList<GlobalVariable> = mutableListOf()


    fun createFunction(name: String, type: FunctionType): FunctionBuilder = FunctionBuilder(name, type)
    @IgnorableReturnValue fun addFunction(func: FunctionValue) = functions.add(func)
    @IgnorableReturnValue fun addFunction(funcBuilder: FunctionBuilder) = functions.add(funcBuilder.build())

    fun addGlobal(variable: GlobalVariable) = globals.add(variable)
    fun addGlobal(name: String, type: Type, value: Value? = null, isConstant: Boolean = true) = globals.add(GlobalVariable(name, type, value, isConstant))

    override fun ir(): String = with(StringBuilder()) {
        return@with toString()
    }
}