package dev.yesyfhhf.basmodmanager.Objects

import dev.yesyfhhf.basmodmanager.BASModManager.fManagerDir
import java.io.File

data class Profile(val name: String, val folder: File) {
    val backupRoot get() = File(fManagerDir, "mod_backups_$name")
    fun exists(): Boolean = folder.isDirectory

    override fun toString() = name
}
