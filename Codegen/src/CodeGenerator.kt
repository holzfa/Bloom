import builtin.nodes.declarations.FunctionView
import builtin.nodes.declarations.ModuleView
import entityTree.EntityTree
import name.NameGenerator
import name.NameTable

class CodeGenerator(bag: MessageBag = MessageBag.bin): MessageCollector<TextRange>(bag, "Code Generator") {
    val module = ModuleBuilder()

    fun run(tree: EntityTree): String {
        val file = tree.root as? FileView
        if (file != null) {
            val names = NameGenerator().walk(tree)
            modules(file.declarations.filterIsInstance<ModuleView>(), names)

            functions(file.declarations, names)
        }

        return module.irCode
    }


    fun modules(modules: List<ModuleView>, names: NameTable) {
        for (module in modules) {
            functions(module.declarations, names)
        }
    }

    fun functions(decls: List<DeclarationView<*>>, names: NameTable) {
        for (func in decls.filterIsInstance<FunctionView>()) {
            module.createFunction(names[func.id] ?: "<error>", type(func.returnType), func.parameters?.map { type(it.type) }.orEmpty())
        }
    }

    fun type(type: TypeView<*>?): Type {
        return if (type != null) I32Type else VoidType
    }
}