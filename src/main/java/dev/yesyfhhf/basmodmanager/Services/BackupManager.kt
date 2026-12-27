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
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class BackupManager {
    fun backupMods(modsDir: File): Boolean {
        if (!modsDir.isDirectory) {
            return false
        }
        val needed = modsDir.walk().filter { it.isFile }.sumOf { it.length() }
        val stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"))
        val backupRoot = File(fManagerDir, "mod_backups_$profileName")
        val target = File(backupRoot, stamp)
        backupRoot.mkdirs()
        if (backupRoot.usableSpace < needed) {
            println("NOT ENOUGH DISK SPACE FOR BACKUP")
            return false
        } else {
            try {
                modsDir.copyRecursively(target)
                return true
            } catch (e: Exception) {
                println("BACKUP FAILED $e")
                target.deleteRecursively()
                return false
            }
        }
        return false
    }
}
