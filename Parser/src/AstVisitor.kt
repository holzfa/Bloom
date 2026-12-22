import io.holzfa.bloom.messages.MessageBag
import io.holzfa.bloom.entityTree.EntityTree
import io.holzfa.bloom.messages.MessageCollector
import io.holzfa.bloom.TextRange
import io.holzfa.bloom.entityTree.EntityId

import java.util.ArrayDeque
import java.util.concurrent.ConcurrentHashMap

abstract class AstVisitor<N, out R: Any>(
    name: String,
    bag: MessageBag = MessageBag.bin
) : MessageCollector<TextRange>(bag, name) {
    protected var tree: EntityTree = EntityTree.placeHolder

    @PublishedApi
    internal val handlers: MutableMap<Class<*>, (node: AstView<*>) -> N> = mutableMapOf()

    @PublishedApi
    internal val resolvedCache = ConcurrentHashMap<Class<*>, (node: AstView<*>) -> N>()

    inline fun <reified T : AstView<*>> register(noinline handler: (node: T) -> N) {
        @Suppress("UNCHECKED_CAST")
        handlers[T::class.java] = handler as (AstView<*>) -> N
        resolvedCache.clear()
    }

    fun visit(node: AstView<*>): N {
        val runtimeClass = node.javaClass
        val handler = resolvedCache.computeIfAbsent(runtimeClass, ::resolveHandler)
        return handler(node)
    }

    private fun resolveHandler(start: Class<*>): (node: AstView<*>) -> N {
        handlers[start]?.let { return it }

        val visited = HashSet<Class<*>>()
        val queue = ArrayDeque<Class<*>>()

        enqueueSupers(start, visited, queue)

        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()
            handlers[current]?.let { return it }
            enqueueSupers(current, visited, queue)
        }

        return this::handleDefault
    }

    private fun enqueueSupers(
        clazz: Class<*>,
        visited: MutableSet<Class<*>>,
        queue: ArrayDeque<Class<*>>
    ) {
        clazz.superclass?.let { superClass ->
            if (visited.add(superClass)) queue.addLast(superClass)
        }
        for (inter in clazz.interfaces) {
            if (visited.add(inter)) queue.addLast(inter)
        }
    }

    open fun walk(tree: EntityTree): R {
        this.tree = tree
        init()

        return convertReturn(visit(tree.root as AstView<*>))
    }

    protected open fun init() = Unit

    protected abstract fun convertReturn(value: N): R
    protected abstract fun handleDefault(node: AstView<*>): N
}