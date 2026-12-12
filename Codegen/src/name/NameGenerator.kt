package name

import AstView
import AstVisitor
import TypeView
import builtin.nodes.IdentifierPath
import builtin.nodes.declarations.ModuleView
import builtin.nodes.declarations.VariableDeclarationView
import builtin.nodes.types.GenericTypeView
import builtin.nodes.types.LambdaTypeView
import builtin.nodes.types.ScalarTypeView
import java.util.Stack

class NameGenerator: AstVisitor<NameTable>("Name Generator") {
    var module: IdentifierPath = IdentifierPath.empty
    var instancePath: Stack<String> = Stack()
    val table = NameTable()

    override fun init() {
        register<ModuleView> {
            module = it.path
            it.declarations.forEach(this::visit)
            table
        }
        register<VariableDeclarationView> { table.add(it.id, name(it.name)) }
    }

    fun name(symbol: String, genericTypes: List<TypeView<*>> = listOf(), parameterTypes: List<TypeView<*>> = listOf()): String {
        val path = instancePath.joinToString(separator = ".")
        val generics = genericTypes.joinToString(separator = ",") { typeName(it) }
        val params = parameterTypes.joinToString(separator = ",") { typeName(it) }

        return "${module}_${path}-${symbol}<${generics}>(${params})"
    }

    fun typeName(type: TypeView<*>): String {
        return when (type) {
            is ScalarTypeView -> type.name.toString()
            is GenericTypeView -> "${type.name}<${type.genericTypes.joinToString(separator = ",")}>"
            is LambdaTypeView -> "(${type.parameters.joinToString(separator = ",")})->${type.returnType}"
            else -> {
                doError("Not a valid type", type.pos)
                "null"
            }
        } + if (type.isNullable) "?" else ""
    }

    override fun handleDefault(node: AstView<*>): NameTable = table
}