/*
import builtin.nodes.AstView
import kotlin.reflect.KClass

*/
/**
 * This will only match the exact class and no super classes
 * @param TReturn The type that is returned by the visit.
 *//*

abstract class AstVisitor<TReturn>(bag: MessageBag = MessageBag.bin): MessageCollector<TextRange>(bag, "") {
    @PublishedApi internal val handlers: MutableMap<KClass<out AstView>, (node: AstView) -> TReturn> = mutableMapOf()

    inline fun <reified T : AstView> register(noinline handler: (node: T) -> TReturn) {
        @Suppress("UNCHECKED_CAST")
        handlers[T::class] = handler as (AstView) -> TReturn
    }

    fun visit(node: AstView): TReturn {
        return handlers[node::class]?.invoke(node) ?: handleDefault(node)
    }

    abstract fun handleDefault(node: AstView): TReturn
}*/
