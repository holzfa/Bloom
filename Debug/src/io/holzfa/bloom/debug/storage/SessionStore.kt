package io.holzfa.bloom.debug.storage

import java.io.File
import java.io.IOException
import java.nio.file.Files
import java.nio.file.StandardCopyOption
import java.security.MessageDigest
import java.util.Properties

data class Session(
    val file: String? = null,
    /** Unsaved text, null if there is none */
    val draft: String? = null,
    /** Hash of the file content the draft is based on */
    val base: String? = null,
    val left: String? = null,
    val right: String? = null,
    val disabled: List<String> = emptyList()
)

object SessionStore {
    private val directory: File = run {
        val windows = System.getProperty("os.name").startsWith("Windows")
        val configured = System.getenv(if (windows) "APPDATA" else "XDG_CONFIG_HOME")?.takeIf { it.isNotBlank() }
        val fallback = File(System.getProperty("user.home"), if (windows) "AppData/Roaming" else ".config")
        File(configured?.let { File(it) } ?: fallback, "bloom-debug")
    }
    private val settingsFile = File(directory, "session.properties")
    private val draftFile = File(directory, "draft.vu")

    fun hash(text: String): String =
        MessageDigest.getInstance("SHA-256").digest(text.toByteArray()).joinToString("") { "%02x".format(it) }

    @Throws(IOException::class)
    fun load(): Session {
        if (!settingsFile.exists()) return Session()

        val properties = Properties()
        settingsFile.reader().use { properties.load(it) }
        fun list(key: String) = properties.getProperty(key, "").split(',').filter { it.isNotEmpty() }

        val hasDraft = properties.getProperty("draft") == "true" && draftFile.exists()
        // Sessions of the previous version stored a list, its first entry was on the right
        val panels = list("panels")
        return Session(
            properties.getProperty("file"),
            if (hasDraft) draftFile.readText() else null,
            properties.getProperty("base"),
            properties.getProperty("left") ?: panels.getOrNull(1),
            properties.getProperty("right") ?: panels.getOrNull(0),
            list("disabled")
        )
    }

    @Throws(IOException::class)
    fun save(session: Session) {
        directory.mkdirs()

        val properties = Properties()
        session.file?.let { properties.setProperty("file", it) }
        session.base?.let { properties.setProperty("base", it) }
        properties.setProperty("draft", (session.draft != null).toString())
        session.left?.let { properties.setProperty("left", it) }
        session.right?.let { properties.setProperty("right", it) }
        properties.setProperty("disabled", session.disabled.joinToString(","))

        session.draft?.let { draft -> replace(draftFile) { it.writeText(draft) } }
        replace(settingsFile) { target -> target.writer().use { properties.store(it, null) } }
        if (session.draft == null) draftFile.delete()
    }

    /** Writes to a temporary file first, so a crash does not leave a half written file */
    private fun replace(target: File, write: (File) -> Unit) {
        val temp = File(directory, target.name + ".tmp")
        write(temp)
        Files.move(temp.toPath(), target.toPath(), StandardCopyOption.REPLACE_EXISTING)
    }
}
