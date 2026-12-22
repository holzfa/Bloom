package io.holzfa.bloom.debug.editor

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

@Composable
fun ConflictDialog(editor: EditorState) {
    AlertDialog(
        // Has to be answered, dismissing does nothing
        onDismissRequest = {},
        title = { Text("File changed on disk") },
        text = {
            Text("${editor.file?.name} was changed since your unsaved draft was stored. Overwrite the draft with the file, or keep the draft?")
        },
        confirmButton = { TextButton(onClick = editor::keepDraft) { Text("Keep draft") } },
        dismissButton = { TextButton(onClick = editor::discardDraft) { Text("Overwrite draft") } }
    )
}
