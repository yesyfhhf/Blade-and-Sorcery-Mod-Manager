/**
 *
 * @author yesyfhhf
 */

/*

This class contains methods used for backups

*/

package dev.yesyfhhf.basmodmanager.Services

import dev.yesyfhhf.basmodmanager.BASModManager.fManagerDir
import dev.yesyfhhf.basmodmanager.BASModManager.profileName
import java.io.File
import java.io.IOException
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class BackupManager {
    // amount of backups to keep, change this value if you want more than one
    // you may have to modify other code to allow yourself to be able to load more than one backup
    private val backupMax = 1

    // the @Throws annotation is mostly redundant, but it's simply here for my own sanity
    @Throws(IOException::class)
    // method to back up mods
    fun backupMods(modsDir: File): Boolean {
        // check if the given dir is a directory
        if (!modsDir.isDirectory) {
            return false
        }

        val needed = modsDir.walk().filter { it.isFile }.sumOf { it.length() }
        val stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"))
        val backupRoot = File(fManagerDir, "mod_backups_$profileName")
        val target = File(backupRoot, stamp)

        backupRoot.mkdirs()
        // make sure the user has enough disk space
        if (backupRoot.usableSpace < needed) {
            println("NOT ENOUGH DISK SPACE FOR BACKUP")
            return false
        } else {
            // do the backups
            try {
                modsDir.copyRecursively(target)
                deleteBackup(backupRoot)
                return true
            // if it fails, delete the copied mods to prevent a partial backup
            } catch (e: Exception) {
                println("BACKUP FAILED $e")
                target.deleteRecursively()
                return false
            }
        }
    }

    // same situation for this @Throws
    @Throws(IOException::class)

    // delete the oldest backup
    fun deleteBackup(modsDir: File): Boolean {
        if (!modsDir.isDirectory) {
            return false
        }
        val backupRoot = File(fManagerDir, "mod_backups_$profileName")
        val backups = backupRoot.listFiles()
            ?.filter { it.isDirectory }
            ?.sortedBy { it.name }
            ?: emptyList()
        backups.dropLast(backupMax).forEach { it.deleteRecursively() }
        return true
    }
}
