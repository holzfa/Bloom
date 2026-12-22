package io.holzfa.bloom.debug.addons

import io.holzfa.bloom.parser.builtin.AstView
import io.holzfa.bloom.debug.IslandsDark
import io.holzfa.bloom.messages.MessageBag
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.holzfa.bloom.debug.DebugAstPrinter
import io.holzfa.bloom.analyser.builtin.SymbolTable
import io.holzfa.bloom.analyser.builtin.SymbolTableBuilder
import io.holzfa.bloom.parser.builtin.builtin.nodes.IdentifierPath
import io.holzfa.bloom.debug.editor.CodeStyle
import io.holzfa.bloom.debug.editor.EditorState
import io.holzfa.bloom.entityTree.EntityTree

/** The id is the path of texts, so collapsed nodes stay collapsed after the next load */
private class SymbolNode(
    val id: String,
    val text: String,
    val children: List<SymbolNode>,
    val isHeader: Boolean = false
)

private class SymbolRow(val node: SymbolNode, val depth: Int)

object SymbolsAddon : Addon {
    override val title = "Symbols"

    private var collapsed by mutableStateOf(setOf<String>())

    @Composable
    override fun Panel(editor: EditorState) {
        val result = editor.parseResult
        val symbols = remember(result) { result?.tree?.let { runCatching { modulesOf(it) } } }
        val modules = symbols?.getOrNull()
        val style = CodeStyle.copy(fontSize = 12.sp)
        val muted = style.copy(color = IslandsDark.comment)

        val status = when {
            result == null -> "Press Load (Ctrl+Enter) to list the symbols."
            result.tree == null -> "Parsing failed, see the messages."
            modules == null -> "Could not build symbols: ${symbols?.exceptionOrNull()?.message}"
            result.source != editor.value.text -> "Outdated, load again."
            modules.isEmpty() -> "No symbols."
            else -> null
        }
        if (status != null) Text(status, style = muted)

        if (modules != null) {
            val rows = remember(modules, collapsed) { buildList { addVisible(modules, 0) } }

            LazyColumn(Modifier.fillMaxSize()) {
                items(rows) { row ->
                    val node = row.node
                    val expandable = node.children.isNotEmpty()
                    val marker = if (!expandable) "" else if (node.id in collapsed) "▸" else "▾"

                    Row(
                        Modifier
                            .fillMaxWidth()
                            .clickable(enabled = expandable) { toggle(node.id) }
                            .padding(start = (row.depth * 10).dp, top = 2.dp)
                    ) {
                        Text(marker, style = muted, modifier = Modifier.width(14.dp))
                        Text(
                            text = node.text,
                            style = if (node.isHeader) muted else style,
                            maxLines = 1,
                            softWrap = false,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }

    private fun toggle(id: String) {
        collapsed = if (id in collapsed) collapsed - id else collapsed + id
    }

    private fun MutableList<SymbolRow>.addVisible(nodes: List<SymbolNode>, depth: Int) {
        for (node in nodes) {
            add(SymbolRow(node, depth))
            if (node.id !in collapsed) addVisible(node.children, depth + 1)
        }
    }

    private fun modulesOf(tree: EntityTree): List<SymbolNode> =
        SymbolTableBuilder(MessageBag()).build(tree).modules.map { (path, table) ->
            val name = if (path == IdentifierPath.empty) "(global)" else path.toString()
            SymbolNode(name, name, groupsOf(table, name), true)
        }

    private fun groupsOf(table: SymbolTable, parent: String): List<SymbolNode> = listOfNotNull(
        group("Types", parent, table.instances) { symbol, id ->
            val text = signature(symbol.instance)
            val path = "$id/$text"
            SymbolNode(path, text, symbol.table?.let { groupsOf(it, path) }.orEmpty())
        },
        group("Functions", parent, table.functions, ::leaf),
        group("Operators", parent, table.operators, ::leaf),
        group("Values", parent, table.values, ::leaf),
        group("Extensions", parent, table.extensions, ::leaf)
    )

    private fun <T> group(name: String, parent: String, items: List<T>, create: (T, String) -> SymbolNode): SymbolNode? {
        if (items.isEmpty()) return null

        val id = "$parent/$name"
        return SymbolNode(id, name, items.map { create(it, id) }, true)
    }

    private fun leaf(node: AstView<*>, parent: String): SymbolNode {
        val text = signature(node)
        return SymbolNode("$parent/$text", text, emptyList())
    }

    /** The first line of the printer output without its position */
    private fun signature(node: AstView<*>): String =
        DebugAstPrinter.visit(node).substringBefore('\n').substringBeforeLast(" @")
}
