package me.tomassetti.kllvm

import java.util.*

interface Instruction {
    val irCode: String
    val type: Type?
}

class ReturnInt(val value: Int) : Instruction {
    override val type get() = null

    override val irCode get() = "ret i32 $value"
}

class Return(val value: Value) : Instruction {
    override val type get() = null

    override val irCode get() = "ret ${value.type.irCode} ${value.irCode}"
}

class ReturnVoid : Instruction {
    override val irCode get() = "ret void"

    override val type get() = VoidType
}

class Load(val value: Value) : Instruction {
    override val irCode get() = "load ${type.irCode}, ${value.type.irCode} ${value.irCode}"
    override val type get() = (value.type as Pointer).element
}

class IfInstruction(val condition: Value, val yesLabel: BlockBuilder, val noLabel: BlockBuilder) : Instruction {
    override val irCode get() = "br ${condition.type.irCode} ${condition.irCode}, label %${yesLabel.name}, label %${noLabel.name}"
    override val type get() = null
}

class JumpInstruction(val label: Label) : Instruction {
    override val irCode get() = "br label %${label.name}"
    override val type get() = null
}

enum class ComparisonType(val code: String) {
    Equal("eq"),
    NotEqual("ne")
}

data class Comparison(val comparisonType: ComparisonType, val left: Value, val right: Value) : Instruction {
    override val irCode get() = "icmp ${comparisonType.code} ${left.type.irCode} ${left.irCode}, ${right.irCode}"
    override val type get() = BooleanType
}

class TempValue(val name: String, val value: Instruction) : Instruction {
    override val irCode get(): String = "%$name = ${value.irCode}"
    val reference get() = LocalValueRef(name, value.type!!)
    override val type get() = value.type!!
}

class Store(val value: Value, val destination: Value) : Instruction {
    override val irCode get(): String {
        return "store ${value.type.irCode} ${value.irCode}, ${destination.type.irCode} ${destination.irCode}"
    }
    override val type get() = null
}

class GetElementPtr(val elementType: Type, val pointer: Value, val index: Value) : Instruction {
    override val irCode get() = "getelementptr inbounds ${elementType.irCode}, ${pointer.type.irCode} ${pointer.irCode}, i64 ${index.irCode}"
    override val type get() = Pointer(elementType)
}

class Call(val returnType: Type, val name: String, vararg params: Value) : Instruction {
    private val _params = LinkedList<Value>()
    init {
        params.forEach { _params.add(it) }
    }
    override val irCode get(): String {
        return "call ${returnType.irCode} @$name(${_params.map {"${it.type.irCode} ${it.irCode}"}.joinToString(separator = ", ")})"
    }
    override val type get() = returnType
}

class CallWithBitCast(val declaration: FunctionDeclaration, vararg params: Value) : Instruction {
    private val _params = LinkedList<Value>()
    init {
        params.forEach { _params.add(it) }
    }
    override val irCode get(): String {
        val argTypesStrs = LinkedList<String>()
        _params.forEach { argTypesStrs.add(it.type.irCode) }
        if (declaration.varargs) {
            argTypesStrs.add("...")
        }
        val adaptedSignature = "${declaration.returnType.irCode} (${argTypesStrs.joinToString(separator = ", ")})"
        val paramsStr = _params.map { "${it.type.irCode} ${it.irCode}" }.joinToString(separator = ", ")
        return "call $adaptedSignature bitcast (${declaration.ptrSignature()} @${declaration.name} to $adaptedSignature*)($paramsStr)"
    }
    override val type get() = declaration.returnType
}

class Printf(val stringFormat: Value, vararg params: Value) : Instruction {
    private val _params = params

    override val irCode get(): String {
        var paramsString = ""
        _params.forEach { paramsString += ", ${it.type.irCode} ${it.irCode}" }
        return "call i32 (i8*, ...) @printf(i8* ${stringFormat.irCode}$paramsString)"
    }
    override val type get() = null
}

class SignedIntDivision(val left: Value, val right: Value) : Instruction {
    override val irCode get() = "sdiv ${type.irCode} ${left.irCode}, ${right.irCode}"
    override val type get() = left.type
}

class UnsignedIntDivision(val left: Value, val right: Value) : Instruction {
    override val irCode get() = "udiv ${type.irCode} ${left.irCode}, ${right.irCode}"
    override val type get() = left.type
}

class FloatDivision(val left: Value, val right: Value) : Instruction {
    override val irCode get() = "fdiv ${type.irCode} ${left.irCode}, ${right.irCode}"
    override val type get() = left.type
}

class IntMultiplication(val left: Value, val right: Value) : Instruction {
    override val irCode get() = "mul ${type.irCode} ${left.irCode}, ${right.irCode}"
    override val type get() = left.type
}

class FloatMultiplication(val left: Value, val right: Value) : Instruction {
    override val irCode get() = "fmul ${type.irCode} ${left.irCode}, ${right.irCode}"
    override val type get() = left.type
}

class IntAddition(val left: Value, val right: Value) : Instruction {
    override val irCode get() = "add ${type.irCode} ${left.irCode}, ${right.irCode}"
    override val type get() = left.type
}

class FloatAddition(val left: Value, val right: Value) : Instruction {
    override val irCode get() = "fadd ${type.irCode} ${left.irCode}, ${right.irCode}"
    override val type get() = left.type
}

class IntSubtraction(val left: Value, val right: Value) : Instruction {
    override val irCode get() = "sub ${type.irCode} ${left.irCode}, ${right.irCode}"
    override val type get() = left.type
}

class FloatSubtraction(val left: Value, val right: Value) : Instruction {
    override val irCode get() = "fsub ${type.irCode} ${left.irCode}, ${right.irCode}"
    override val type get() = left.type
}

class ConversionFloatToSignedInt(val value: Value, val targetType: Type) : Instruction {
    override val irCode get() = "fptosi ${value.type.irCode} ${value.irCode} to ${targetType.irCode}"

    override val type get() = targetType
}

class ConversionFloatToUnsignedInt(val value: Value, val targetType: Type) : Instruction {
    override val irCode get() = "fptoui ${value.type.irCode} ${value.irCode} to ${targetType.irCode}"

    override val type get() = targetType
}

class ConversionSignedIntToFloat(val value: Value, val targetType: Type) : Instruction {
    override val irCode get() = "sitofp ${value.type.irCode} ${value.irCode} to ${targetType.irCode}"

    override val type get() = targetType
}

class ConversionUnsignedIntToFloat(val value: Value, val targetType: Type) : Instruction {
    override val irCode get() = "uitofp ${value.type.irCode} ${value.irCode} to ${targetType.irCode}"

    override val type get() = targetType
}
