package io.holzfa.bloom.debug.editor

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.key
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.isCtrlPressed
import androidx.compose.ui.input.key.isShiftPressed
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import io.holzfa.bloom.debug.IslandsDark
import io.holzfa.bloom.debug.MessagePanel
import io.holzfa.bloom.debug.addons.AddonPanel
import io.holzfa.bloom.debug.addons.SideSelector
import io.holzfa.bloom.debug.addons.OverlayMenu
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun AstVisualizer(editor: EditorState) {
    val scope = rememberCoroutineScope()
    // At most two, the first one is shown right of the editor and the second one left of it
    // Debounced, every change restarts the delay
    LaunchedEffect(editor) {
        snapshotFlow { editor.session() }.collectLatest {
            delay(500.milliseconds)
            editor.persist()
        }
    }

    val colors = darkColorScheme(
        primary = IslandsDark.accent,
        background = IslandsDark.frame,
        surface = IslandsDark.frame,
        onBackground = IslandsDark.text,
        onSurface = IslandsDark.text,
        secondaryContainer = IslandsDark.button,
        onSecondaryContainer = IslandsDark.text
    )

    fun open() {
        scope.launch { FileDialogs.open()?.let { editor.load(it) } }
    }

    fun saveAs() {
        scope.launch { FileDialogs.save(editor.file?.nameWithoutExtension ?: "untitled")?.let { editor.save(it) } }
    }

    fun save() {
        if (editor.file != null) editor.save() else saveAs()
    }

    fun parse() {
        scope.launch { editor.parse() }
    }

    MaterialExpressiveTheme(colorScheme = colors) {
        if (editor.hasConflict) ConflictDialog(editor)

        Surface(
            modifier = Modifier
                .fillMaxSize()
                .onPreviewKeyEvent { event ->
                    if (event.type == KeyEventType.KeyDown && event.isCtrlPressed) {
                        when (event.key) {
                            Key.O -> { open(); true }
                            Key.S -> { if (event.isShiftPressed) saveAs() else save(); true }
                            Key.Enter -> { parse(); true }
                            else -> false
                        }
                    } else {
                        false
                    }
                },
            color = IslandsDark.frame
        ) {
            Column(Modifier.fillMaxSize().padding(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Toolbar(editor, onOpen = ::open, onSave = ::save, onSaveAs = ::saveAs, onParse = ::parse)

                Row(Modifier.weight(1f).fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    editor.leftPanel?.let { addon ->
                        key(addon) { AddonPanel(addon, editor) { editor.selectLeft(null) } }
                    }

                    Surface(
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                        shape = RoundedCornerShape(14.dp),
                        color = IslandsDark.editorBackground
                    ) {
                        Box(Modifier.fillMaxSize()) {
                            CodeEditor(editor)
                            OverlayMenu(Modifier.align(Alignment.TopEnd).padding(end = 12.dp, top = 4.dp))
                        }                    }

                    editor.rightPanel?.let { addon ->
                        key(addon) { AddonPanel(addon, editor) { editor.selectRight(null) } }
                    }
                }

                MessagePanel(editor, Modifier.fillMaxWidth().height(180.dp))
            }
        }
    }
}

@Composable
private fun Toolbar(
    editor: EditorState,
    onOpen: () -> Unit,
    onSave: () -> Unit,
    onSaveAs: () -> Unit,
    onParse: () -> Unit
) {
    Row(verticalAlignment = Alignment.Top) {
        SideSelector("Left", editor.leftPanel, editor::selectLeft)

        Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = onOpen) { Text("Open") }
                FilledTonalButton(onClick = onSave) { Text("Save") }
                TextButton(onClick = onSaveAs) { Text("Save as…") }
                Button(onClick = onParse, enabled = !editor.isParsing) { Text("Load") }
            }

            val message = editor.message
            Text(
                text = message ?: editor.file?.absolutePath ?: "No file",
                color = if (message != null) IslandsDark.error else IslandsDark.comment,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        SideSelector("Right", editor.rightPanel, editor::selectRight)
    }
}
