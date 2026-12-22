package io.holzfa.bloom.debug.addons

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.AnnotatedString
import io.holzfa.bloom.debug.editor.EditorState
import io.holzfa.bloom.debug.parser.ParseView

/** A toggle for something an addon draws into the editor */
class AddonSetting(val label: String) {
    var enabled by mutableStateOf(true)
}

/** An extension of the debugger, new ones are added to [Addons.all] */
interface Addon {
    val title: String

    /** Whether it can be opened in a side panel */
    val hasPanel: Boolean get() = true

    /** Listed in the overlay menu, empty if nothing is drawn into the editor */
    val editorSettings: List<AddonSetting> get() = emptyList()

    /** Adds styles to the editor text, has to check its own settings */
    fun decorate(text: AnnotatedString.Builder, view: ParseView) {}

    @Composable
    fun Panel(editor: EditorState)
}

object Addons {
    val all: List<Addon> = listOf(AstAddon, SymbolsAddon)
}
