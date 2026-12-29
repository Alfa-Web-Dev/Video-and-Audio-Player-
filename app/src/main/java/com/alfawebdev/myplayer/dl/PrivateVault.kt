package com.alfawebdev.myplayer.dl

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import java.io.File
import java.security.MessageDigest
import java.security.SecureRandom

/** PIN-protected folder inside the app's own storage: files here never show up in the gallery or other apps. */
object PrivateVault {
    private fun prefs(c: Context) = c.getSharedPreferences("vault", Context.MODE_PRIVATE)
    private fun dir(c: Context) = File(c.filesDir, "vault").apply { mkdirs() }

    fun hasPin(c: Context) = prefs(c).contains("hash")

    private fun hash(pin: String, salt: String): String =
        MessageDigest.getInstance("SHA-256").digest((salt + pin).toByteArray()).joinToString("") { "%02x".format(it) }

    fun setPin(c: Context, pin: String) {
        val salt = ByteArray(8).also { SecureRandom().nextBytes(it) }.joinToString("") { "%02x".format(it) }
        prefs(c).edit().putString("salt", salt).putString("hash", hash(pin, salt)).apply()
    }

    fun check(c: Context, pin: String): Boolean {
        val p = prefs(c)
        return p.getString("hash", null) == hash(pin, p.getString("salt", "") ?: "")
    }

    fun files(c: Context): List<File> = dir(c).listFiles()?.filter { it.isFile }?.sortedByDescending { it.lastModified() } ?: emptyList()

    fun add(c: Context, uri: Uri): Boolean = runCatching {
        var name = "file_${System.currentTimeMillis()}"
        c.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use {
            if (it.moveToFirst()) it.getString(0)?.let { n -> name = n }
        }
        var target = File(dir(c), name)
        if (target.exists()) target = File(dir(c), "${System.currentTimeMillis()}_$name")
        c.contentResolver.openInputStream(uri)!!.use { i -> target.outputStream().use { i.copyTo(it, 256 * 1024) } }
        true
    }.getOrDefault(false)

    /** Copies a finished download in, then removes the public copy. */
    fun moveIn(c: Context, uri: Uri): Boolean {
        if (!add(c, uri)) return false
        runCatching { c.contentResolver.delete(uri, null, null) }
        return true
    }

    fun remove(f: File) = f.delete()
}
