package addons

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import editor.EditorState
import parser.ParseView
import parser.categoryColor

object AstAddon : Addon {
    override val title = "AST"
    override val hasPanel = false

    val nodeTints = AddonSetting("Node tints")
    val hoverInfo = AddonSetting("Node info on hover")

    override val editorSettings = listOf(nodeTints, hoverInfo)

    override fun decorate(text: AnnotatedString.Builder, view: ParseView) {
        if (!nodeTints.enabled) return

        for (entry in view.entries) {
            if (!entry.isValid) continue
            val color = categoryColor(entry.node).copy(alpha = 0.14f + 0.06f * (entry.depth % 3))
            text.addStyle(SpanStyle(background = color), entry.start, minOf(entry.end, text.length))
        }
    }

    @Composable
    override fun Panel(editor: EditorState) {}
}
