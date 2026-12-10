import builtin.nodes.AstView
import entityTree.EntityTree
import kotlin.reflect.KClass

abstract class AstVisitor<TReturn>(name: String, bag: MessageBag = MessageBag.bin): MessageCollector<TextRange>(bag, name) {
    @PublishedApi internal val handlers: MutableMap<KClass<out AstView<*>>, (node: AstView<*>) -> TReturn> = mutableMapOf()

    inline fun <reified T : AstView<*>> register(noinline handler: (node: T) -> TReturn) {
        @Suppress("UNCHECKED_CAST")
        handlers[T::class] = handler as (AstView<*>) -> TReturn
    }

    fun visit(node: AstView<*>): TReturn {
        val handler = handlers[node::class] ?: this::handleDefault
        return handler(node)
    }

    fun walk(tree: EntityTree): TReturn {
        init()

        return visit(tree.root as AstView<*>)
    }

    protected open fun init() = Unit

    abstract fun handleDefault(node: AstView<*>): TReturn
}
