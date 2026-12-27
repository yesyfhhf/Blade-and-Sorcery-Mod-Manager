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
    private val backupRoot get() = File(fManagerDir, "mod_backups_$profileName")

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
                println("Backup created successfully!")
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
        val backups = backupRoot.listFiles()
            ?.filter { it.isDirectory }
            ?.sortedBy { it.name }
            ?: emptyList()
        backups.dropLast(backupMax).forEach { it.deleteRecursively() }
        return true
    }

    // same situation for this @Throws
    @Throws(IOException::class)

    // load the backup for the current profile
    fun loadBackup(modsDir: File): Boolean {
        if (!modsDir.isDirectory) {
            return false
        }

        // get the backup file
        val backup = backupRoot.listFiles()
            ?.filter { it.isDirectory }
            ?.maxByOrNull { it.name }

        val needed: Long = backup?.walk()?.filter { it.isFile }?.sumOf { it.length() } ?: return false

        // SAFETY MEASURE: ensure that there is enough space to copy
        if (modsDir.usableSpace < needed) {
            return false
        }
        else {
            // SAFETY MEASURE: in case of an error while transferring so the user can retry
            try {
                // ensure that it actually can delete the original mods
                if (!modsDir.deleteRecursively()) return false

                modsDir.deleteRecursively()
                backup.copyRecursively(modsDir)
                println("LOAD SUCCESSFUL")
                try {
                    val table = TableManager()
                    table.AddMods(modsDir.toString())
                } catch (e: IOException) {
                    println("RELOAD FAILED $e")
                }
                return true
            } catch (e: Exception) {
                println("LOAD FAILED $e")
                return false
            }

        }
    }
}
