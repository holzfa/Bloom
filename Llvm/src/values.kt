package me.tomassetti.kllvm

interface Value {
    val irCode : String
    val type : Type
}

class StringReference(val stringConst: StringConst) : Value {
    override val type get() = Pointer(I8Type)

    override val irCode get() = "@${stringConst.id}"
}

data class LocalValueRef(val name: String, override val type: Type) : Value {
    override val irCode get() = "%$name"
}

data class GlobalValueRef(val name: String, val globalType: Type) : Value {
    override val type get() = Pointer(globalType)

    override val irCode get() = "@$name"
}

class IntConst(val value: Int, override val type: Type) : Value {
    override val irCode get() = "$value"
}

class FloatConst(val value: Float, override val type: Type) : Value {
    override val irCode get() = "$value"
}

data class Null(override val type: Type) : Value {
    override val irCode get() = "null"
}