package io.holzfa.bloom.debug

import io.holzfa.bloom.parser.builtin.AstView
import io.holzfa.bloom.parser.builtin.AstVisitor
import io.holzfa.bloom.parser.builtin.DeclarationView
import io.holzfa.bloom.parser.builtin.builtin.nodes.ExtensionNameView
import io.holzfa.bloom.parser.builtin.FileView
import io.holzfa.bloom.parser.builtin.builtin.nodes.GenericView
import io.holzfa.bloom.parser.builtin.builtin.nodes.ImplementationView
import io.holzfa.bloom.parser.builtin.builtin.nodes.Modifier
import io.holzfa.bloom.parser.builtin.builtin.nodes.OperatorNameView
import io.holzfa.bloom.parser.builtin.builtin.nodes.ParameterView
import io.holzfa.bloom.parser.builtin.builtin.nodes.ScalarNameView
import builtin.nodes.declarations.*
import io.holzfa.bloom.parser.builtin.builtin.nodes.types.GenericTypeView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.ClassView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.ComplementObjectView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.ConstructorView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.EnumMemberView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.EnumView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.ExtensionsView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.FunctionView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.ImportView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.ModuleView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.ObjectView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.PropertyView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.StructView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.TraitView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.VariableDeclarationView
import io.holzfa.bloom.parser.builtin.builtin.nodes.types.LambdaTypeView
import io.holzfa.bloom.parser.builtin.builtin.nodes.types.ScalarTypeView

/** Quick debug dump: one line per declaration, nested declarations indented, everything else inlined */
object DebugAstPrinter: AstVisitor<String>("Debug Printer") {
    init {
        register<FileView> { it.declarations.joinToString("\n") { n -> visit(n) } }

        register<ImportView> {
            val text: String = if (it.selection != null) {
                "from ${it.path} import ${it.selection!!.joinToString()}"
            } else {
                "import ${it.path}"
            }

            line(it, text)
        }
        register<ModuleView> { tree(line(it, "module ${it.path}"), it.declarations) }

        // Declaration Nodes
        register<StructView> {
            tree(
                line(it, "${mods(it.modifiers)}struct ${it.name}${generics(it.generics)}${params(it.parameters)}${bases(it.bases)}${bodyNote(it.declarations)}"),
                it.declarations
            )
        }
        register<ClassView> {
            tree(
                line(it, "${mods(it.modifiers)}class ${it.name}${generics(it.generics)}${params(it.parameters)}${bases(it.bases)}${bodyNote(it.declarations)}"),
                it.declarations
            )
        }
        register<TraitView> {
            tree(
                line(it, "${mods(it.modifiers)}trait ${it.name}${generics(it.generics)}${params(it.parameters)}${bases(it.bases)}${bodyNote(it.declarations)}"),
                it.declarations
            )
        }
        register<ObjectView> {
            tree(
                line(it, "${mods(it.modifiers)}object ${it.name}${bases(it.bases)}${bodyNote(it.declarations)}"),
                it.declarations
            )
        }
        register<ComplementObjectView> {
            tree(line(it, "complement object${bodyNote(it.declarations)}"), it.declarations)
        }
        register<ExtensionsView> {
            tree(line(it, "extensions ${visit(it.targetType)}${bodyNote(it.declarations)}"), it.declarations)
        }
        register<EnumView> {
            val base = it.base?.let { b -> " : ${base(b)}" } ?: ""
            val head = line(it, "${mods(it.modifiers)}enum ${it.name}${params(it.parameters)}$base")
            head + it.members.orEmpty().joinToString("") { m -> "\n" + indent(visit(m)) }
        }
        register<EnumMemberView> {
            "${it.name}(${it.values?.count()?.toString() ?: "none"})"
        }

        register<FunctionView> {
            val ret = it.returnType?.let { t -> " -> ${visit(t)}" } ?: ""
            line(it, "${mods(it.modifiers)}fun ${if (it.name != null) visit(it.name!!) else ""}${generics(it.generics)}${params(it.parameters)}$ret${blockNote(it.body?.statements?.size)}")
        }
        register<ConstructorView> {
            line(it, "${mods(it.modifiers)}constructor${params(it.parameters)}${blockNote(it.body?.statements?.size)}")
        }
        register<PropertyView> {
            val type = it.type?.let { t -> ": ${visit(t)}" } ?: ""
            val flags = (if (it.getter != null) " [get]" else "") +
                    (if (it.setter != null) " [set]" else "") +
                    (if (it.initializer != null) " [init]" else "")
            line(it, "${mods(it.modifiers)}prop ${if (it.name != null) visit(it.name!!) else ""}$type$flags")
        }
        register<VariableDeclarationView> {
            val type = it.type?.let { t -> ": ${visit(t)}" } ?: ""
            val init = if (it.initializer != null) " [init]" else ""
            line(it, "${mods(it.modifiers)}${it.kind} ${it.name}$type$init")
        }

        // Support Nodes
        register<GenericView> {
            val text = if (it.constraints.count() > 1) {
                it.constraints.joinToString(prefix = "(", postfix = ")")
            } else {
                it.constraints.firstOrNull()?.toString()
            }

            "${it.name}: $text"
        }

        register<ScalarTypeView> { if (it.isNullable) "${it.name}?" else "${it.name}" }
        register<GenericTypeView> {
            val generics = it.genericTypes.joinToString { g -> visit(g) }
            val type = "${it.name}<$generics>"

            if (it.isNullable) "$type?"
            else type
        }
        register<LambdaTypeView> {
            val params = it.parameters.joinToString { g -> visit(g) }
            val type = "($params) -> ${visit(it.returnType)}"

            if (it.isNullable) "$type?"
            else type
        }

        register<ScalarNameView> { it.text }
        register<OperatorNameView> { it.op.toString() }
        register<ExtensionNameView> { "${visit(it.type)}.${if (it.extension != null) visit(it.extension!!) else ""}" }

        register<ParameterView> {
            val builder = StringBuilder()
            if (it.modifiers.isNotEmpty()) builder.append("${it.modifiers.joinToString(" ")} ")
            if (it.kind != null) builder.append("${it.kind} ")

            "$builder${it.name}: ${visit(it.type)}"
        }
    }

    override fun handleDefault(node: AstView<*>): String {
        return "<unhandled ${node.javaClass.simpleName}> @${node.pos}"
    }

    private fun line(node: AstView<*>, text: String): String = "$text @${node.pos}"

    private fun indent(text: String): String = text.lines().joinToString("\n") { "  $it" }

    private fun tree(head: String, children: List<DeclarationView<*>>?): String =
        head + children.orEmpty().joinToString("") { "\n" + indent(visit(it)) }

    private fun mods(modifiers: Set<Modifier>): String =
        if (modifiers.isEmpty()) "" else modifiers.joinToString(" ") { it.name.lowercase() } + " "

    private fun generics(list: List<GenericView>?): String =
        if (list.isNullOrEmpty()) "" else "<${list.joinToString { visit(it) }}>"

    private fun params(list: List<ParameterView>?): String =
        if (list == null) "" else "(${list.joinToString { visit(it) }})"

    private fun base(node: ImplementationView): String {
        val args = node.parameters
        return visit(node.type) + if (args != null) "(${args.size} args)" else ""
    }

    private fun bases(list: List<ImplementationView>?): String =
        if (list.isNullOrEmpty()) "" else " : " + list.joinToString { base(it) }

    private fun bodyNote(declarations: List<DeclarationView<*>>?): String =
        if (declarations == null) " (no body)" else ""

    private fun blockNote(statements: Int?): String =
        if (statements == null) " (no body)" else " {$statements}"
}
