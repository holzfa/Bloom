package io.holzfa.bloom.llvm

import io.holzfa.bloom.llvm.types.*
import io.holzfa.bloom.llvm.values.Null
import io.holzfa.bloom.llvm.values.StringConst
import io.holzfa.bloom.llvm.variables.GlobalVariable
import java.util.*

class ModuleBuilder {
    private val stringConsts = HashMap<String, StringConst>()
    private val importedDeclarations = LinkedList<String>()
    private val importedDefinitions = LinkedList<String>()
    private val declarations = LinkedList<FunctionDeclaration>()
    private val functions = LinkedList<FunctionBuilder>()
    private val globalVariables = LinkedList<GlobalVariable>()

    fun intGlobalVariable(name: String, type: Type = I32Type, value: Int = 0) : GlobalVariable {
        val gVar = GlobalVariable(name, type, value)
        globalVariables.add(gVar)
        return gVar
    }

    fun floatGlobalVariable(name: String, type: Type = FloatType, value: Float = 0.0f) : GlobalVariable {
        val gVar = GlobalVariable(name, type, value)
        globalVariables.add(gVar)
        return gVar
    }

    fun stringGlobalVariable(name: String, type: Type = Pointer(I8Type), value: Any = Null(Pointer(I8Type))) : GlobalVariable {
        val gVar = GlobalVariable(name, type, value)
        globalVariables.add(gVar)
        return gVar
    }

    fun globalVariable(name: String, type: Type, value: Any) : GlobalVariable {
        val gVar = GlobalVariable(name, type, value)
        globalVariables.add(gVar)
        return gVar
    }

    fun stringConstForContent(content: String) : StringConst {
        if (!stringConsts.containsKey(content)) {
            stringConsts[content] = StringConst("stringConst${stringConsts.size}", content)
        }
        return stringConsts[content]!!
    }

    fun addDeclaration(declaration: FunctionDeclaration) {
        declarations.add(declaration)
    }

    fun addImportedDeclaration(code: String) {
        importedDeclarations.add(code)
    }

    fun addImportedDefinition(code: String) {
        importedDefinitions.add(code)
    }

    fun createFunction(name: String, returnType: Type, paramTypes: List<Type>) : FunctionBuilder {
        val function = FunctionBuilder(this, name, returnType, paramTypes)
        functions.add(function)
        return function
    }

    fun createMainFunction() : FunctionBuilder {
        return createFunction("main", I32Type, listOf(I32Type, Pointer(Pointer(I8Type))))
    }

    val irCode: String get() = """|${stringConsts.values.joinToString(separator = "\n") { it.irDeclaration() }}
                  |${globalVariables.joinToString(separator = "\n") { it.irDeclaration() }}
                  |
                  |${importedDefinitions.joinToString(separator = "\n")}
                  |${declarations.joinToString(separator = "\n") { it.irDeclaration() }}
                  |
                  |${functions.joinToString(separator = "\n\n") { it.irCode }}
                  |
                  |${importedDeclarations.joinToString(separator = "\n")}
                  |""".trimMargin("|")
}