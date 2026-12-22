package io.holzfa.bloom.debug.editor

import io.holzfa.bloom.debug.addons.Addon
import io.holzfa.bloom.debug.addons.Addons
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import io.holzfa.bloom.debug.parser.ParseResult
import io.holzfa.bloom.debug.parser.runParse
import io.holzfa.bloom.debug.storage.Session
import io.holzfa.bloom.debug.storage.SessionStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.IOException

/** A request to jump to a region of the text, a new instance is created for every request */
class RevealRequest(val start: Int, val end: Int)

class EditorState {
    var value by mutableStateOf(TextFieldValue(""))
        private set
    var file by mutableStateOf<File?>(null)
        private set
    /** Offsets of the opening brackets of the folded regions */
    var folded by mutableStateOf<Set<Int>>(emptySet())
        private set
    var message by mutableStateOf<String?>(null)
        private set

    var parseResult by mutableStateOf<ParseResult?>(null)
        private set
    var isParsing by mutableStateOf(false)
        private set
    var revealRequest by mutableStateOf<RevealRequest?>(null)
        private set

    var leftPanel by mutableStateOf<Addon?>(null)
        private set
    var rightPanel by mutableStateOf<Addon?>(null)
        private set

    /** The file changed on disk since the restored draft was stored */
    var hasConflict by mutableStateOf(false)
        private set

    private var savedText by mutableStateOf("")

    /** Stays false if the session could not be read, so it is not overwritten */
    private var canPersist = false

    val isDirty: Boolean get() = value.text != savedText

    val title: String
        get() = (file?.name ?: "Untitled") + (if (isDirty) " ●" else "") + " - Vura Ast Debugger"

    init {
        restore()
    }

    fun edit(new: TextFieldValue) {
        if (new.text != value.text) folded = shiftFolds(value.text, new.text, folded)
        value = new
    }

    fun load(target: File) {
        try {
            val text = target.readText()
            value = TextFieldValue(text)
            savedText = text
            file = target
            folded = emptySet()
            parseResult = null
            message = null
        } catch (e: IOException) {
            message = "Could not open ${target.name}: ${e.message}"
        }
    }

    /** Saves to the given file or to the current one, returns false if there is no target or writing failed */
    fun save(target: File? = file): Boolean {
        if (target == null) return false

        return try {
            target.writeText(value.text)
            file = target
            savedText = value.text
            message = null
            true
        } catch (e: IOException) {
            message = "Could not save ${target.name}: ${e.message}"
            false
        }
    }

    private fun restore() {
        val session = try {
            SessionStore.load()
        } catch (e: Exception) {
            message = "Could not restore the session: ${e.message}"
            return
        }
        canPersist = true

        fun panel(title: String?) = Addons.all.find { it.title == title && it.hasPanel }
        selectLeft(panel(session.left))
        selectRight(panel(session.right))
        for (addon in Addons.all) {
            for (setting in addon.editorSettings) setting.enabled = "${addon.title}/${setting.label}" !in session.disabled
        }

        val target = session.file?.let { File(it) }
        if (target != null) load(target)

        val draft = session.draft ?: return
        // The file is kept even if it is gone, saving creates it again
        file = target
        hasConflict = target != null && target.exists() && draft != savedText &&
                session.base != SessionStore.hash(savedText)
        value = TextFieldValue(draft)
    }

    // An addon can only be on one side
    fun selectLeft(addon: Addon?) {
        if (addon != null && rightPanel == addon) rightPanel = null
        leftPanel = addon
    }

    fun selectRight(addon: Addon?) {
        if (addon != null && leftPanel == addon) leftPanel = null
        rightPanel = addon
    }

    fun keepDraft() {
        hasConflict = false
    }

    fun discardDraft() {
        value = TextFieldValue(savedText)
        hasConflict = false
    }

    /** What has to be stored, null while nothing may be written */
    fun session(): Session? {
        if (!canPersist || hasConflict) return null

        val disabled = Addons.all.flatMap { addon ->
            addon.editorSettings.filter { !it.enabled }.map { "${addon.title}/${it.label}" }
        }
        return Session(
            file?.absolutePath,
            if (isDirty) value.text else null,
            if (isDirty) SessionStore.hash(savedText) else null,
            leftPanel?.title,
            rightPanel?.title,
            disabled
        )
    }

    fun persist() {
        val session = session() ?: return

        try {
            SessionStore.save(session)
        } catch (e: IOException) {
            message = "Could not store the session: ${e.message}"
        }
    }

    suspend fun parse() {
        if (isParsing) return
        isParsing = true

        try {
            val source = value.text
            val path = file?.path ?: "untitled.vu"
            parseResult = withContext(Dispatchers.Default) { runParse(source, path) }
        } finally {
            isParsing = false
        }
    }

    fun toggleFold(open: Int) {
        folded = if (open in folded) folded - open else folded + open
    }

    fun unfold(opens: Collection<Int>) {
        if (opens.isNotEmpty()) folded = folded - opens.toSet()
    }

    fun select(start: Int, end: Int) {
        val length = value.text.length
        value = value.copy(selection = TextRange(start.coerceIn(0, length), end.coerceIn(0, length)))
    }

    fun reveal(start: Int, end: Int) {
        revealRequest = RevealRequest(start, end)
    }

    fun consumeReveal() {
        revealRequest = null
    }
}
