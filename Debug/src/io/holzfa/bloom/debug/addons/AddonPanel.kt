package io.holzfa.bloom.debug.addons

import io.holzfa.bloom.debug.IslandsDark
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.holzfa.bloom.debug.editor.EditorState

@Composable
fun AddonPanel(addon: Addon, editor: EditorState, onClose: () -> Unit) {
    Surface(
        modifier = Modifier.width(320.dp).fillMaxHeight(),
        shape = RoundedCornerShape(14.dp),
        color = IslandsDark.editorBackground
    ) {
        Column(Modifier.fillMaxSize().padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(addon.title, modifier = Modifier.weight(1f))
                TextButton(onClick = onClose) { Text("✕") }
            }
            addon.Panel(editor)
        }
    }
}
