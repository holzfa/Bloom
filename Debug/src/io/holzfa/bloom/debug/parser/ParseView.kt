package io.holzfa.bloom.debug.parser

import io.holzfa.bloom.parser.builtin.AstView
import io.holzfa.bloom.parser.builtin.DeclarationView
import io.holzfa.bloom.parser.builtin.ExpressionView
import io.holzfa.bloom.messages.Message
import io.holzfa.bloom.messages.Severity
import io.holzfa.bloom.parser.builtin.StatementView
import io.holzfa.bloom.TextPos
import io.holzfa.bloom.TextRange
import io.holzfa.bloom.parser.builtin.TypeView
import io.holzfa.bloom.Vec2
import io.holzfa.bloom.debug.addons.Addons
import io.holzfa.bloom.debug.addons.AstAddon
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import io.holzfa.bloom.debug.IslandsDark
import java.io.Serializable

class NodeEntry(
    val node: AstView<*>,
    val info: NodeInfo,
    val start: Int,
    val end: Int,
    val depth: Int,
    val parent: NodeEntry?
) {
    val name: String get() = node::class.simpleName ?: "Node"
    val isValid: Boolean get() = start in 0..<end

    /** From the outermost node down to this one */
    val chain: List<NodeEntry> get() = generateSequence(this) { it.parent }.toList().reversed()
}

class MessageRegion(val message: Message<Serializable>, val start: Int, val end: Int)

/** Everything the editor needs to know about one parse result, all offsets refer to `result.source` */
class ParseView(result: ParseResult) {
    val entries: List<NodeEntry>
    val messages: List<MessageRegion>
    private val byMessage: Map<Message<Serializable>, MessageRegion>

    init {
        val source = result.source
        val lineStarts = lineStartsOf(source)

        val nodes = ArrayList<NodeEntry>()
        result.tree?.let { tree ->
            for (child in NodeInspector.visit(tree.root as AstView<*>).children) walk(child, null, 0, nodes, lineStarts, source.length)
        }
        entries = nodes

        messages = result.messages.mapNotNull { message ->
            regionOf(message.pos, lineStarts, source.length)?.let { (start, end) -> MessageRegion(message, start, end) }
        }
        byMessage = messages.associateBy { it.message }
    }

    fun regionOf(message: Message<Serializable>): MessageRegion? = byMessage[message]

    /** The innermost node that contains the offset */
    fun nodeAt(offset: Int): NodeEntry? {
        if (!AstAddon.hoverInfo.enabled) return null

        return entries
            .filter { it.isValid && offset >= it.start && offset < it.end }
            .maxWithOrNull(compareBy<NodeEntry> { it.depth }.thenBy { it.start })
    }

    fun messagesAt(offset: Int): List<MessageRegion> = messages.filter { offset >= it.start && offset < it.end }

    /** Addon decorations, errors last so they win over everything. The hovered node is drawn by the editor */
    fun overlay(base: AnnotatedString): AnnotatedString = buildAnnotatedString {
        append(base)

        for (addon in Addons.all) addon.decorate(this, this@ParseView)

        for (region in messages) {
            if (region.message.severity != Severity.Error) continue
            addStyle(SpanStyle(background = IslandsDark.errorBackground), region.start, minOf(region.end, base.length))
        }
    }
}

internal fun categoryColor(node: AstView<*>): Color = when (node) {
    is DeclarationView -> IslandsDark.declarationTint
    is StatementView -> IslandsDark.statementTint
    is ExpressionView -> IslandsDark.expressionTint
    is TypeView -> IslandsDark.typeTint
    else -> IslandsDark.otherTint
}

private fun walk(
    node: AstView<*>,
    parent: NodeEntry?,
    depth: Int,
    out: MutableList<NodeEntry>,
    lineStarts: IntArray,
    length: Int
) {
    val info = NodeInspector.visit(node)
    val start = vecOffset(lineStarts, node.pos.start)
    val end = vecOffset(lineStarts, node.pos.end).let { if (it < 0) it else minOf(it, length) }

    val entry = NodeEntry(node, info, start, end, depth, parent)
    out.add(entry)

    for (child in info.children) walk(child, entry, depth + 1, out, lineStarts, length)
}

private fun vecOffset(lineStarts: IntArray, vec: Vec2): Int {
    val lineStart = lineStarts.getOrNull(vec.x - 1) ?: return -1
    return lineStart + vec.y - 1
}

/** Message positions are either a TextPos (lexer) or a TextRange (parser), ranges can be empty or inverted */
private fun regionOf(pos: Serializable, lineStarts: IntArray, length: Int): Pair<Int, Int>? {
    var start: Int
    var end: Int

    when (pos) {
        is TextPos -> {
            start = offsetOf(lineStarts, pos)
            end = start + pos.length
        }
        is TextRange -> {
            start = vecOffset(lineStarts, pos.start)
            end = vecOffset(lineStarts, pos.end)
        }
        else -> return null
    }

    if (start < 0 || end < 0) return null
    if (end < start) {
        val swap = start
        start = end
        end = swap
    }
    if (end == start) end = start + 1
    if (start >= length) {
        start = length - 1
        end = length
    }
    end = minOf(end, length)

    return if (start in 0 until end) start to end else null
}
