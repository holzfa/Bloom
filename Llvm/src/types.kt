package me.tomassetti.kllvm

interface Type {
    val irCode: String
    val isFloatingPointType: Boolean get() = false
    val isIntegerType : Boolean get() = false
}

object BooleanType : Type {
    override val isIntegerType get() = true
    override val irCode get() = "i1"
}

object I8Type : Type {
    override val isIntegerType get() = true
    override val irCode get() = "i8"
}

object I32Type : Type {
    override val isIntegerType get() = true
    override val irCode get() = "i32"
}

object I64Type : Type {
    override val isIntegerType get() = true

    override val irCode get() = "i64"
}

object FloatType : Type {
    override val isFloatingPointType get() = true
    override val irCode get() = "float"
}

object DoubleType : Type {
    override val isFloatingPointType get() = true
    override val irCode get() = "double"
}

data class Pointer(val element: Type) : Type {
    override val irCode get() = "ptr"
}

object VoidType : Type {
    override val irCode get() = "void"
}

class CustomType(val code: String) : Type {
    override val irCode get() = code
}
