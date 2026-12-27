/**
 *
 * @author yesyfhhf
 */

/*

This class has methods for profile management

 */

package dev.yesyfhhf.basmodmanager.Services

import dev.yesyfhhf.basmodmanager.BASModManager.fManagerDir
import dev.yesyfhhf.basmodmanager.BASModManager.profileName
import dev.yesyfhhf.basmodmanager.BASModManager.tProfileNameField
import dev.yesyfhhf.basmodmanager.Objects.Profile
import dev.yesyfhhf.basmodmanager.Safety.ProfileSafety
import java.io.File
import java.io.IOException

class ProfileManager {
    public val profileRoot get() = File(fManagerDir, "profiles")
    public var profileDir = File(profileRoot, "profile_$profileName")

    fun createProfile(modsDir: File): Boolean {
        if (!modsDir.isDirectory) {
            return false
        }
        val oldProfile = Profile(profileName, profileDir)
        if (oldProfile.folder.exists()) {
            try {
                val psf = ProfileSafety()
                    .verifyCreateProfile(modsDir, oldProfile.folder)
                oldProfile.folder.deleteRecursively()
                modsDir.copyRecursively(oldProfile.folder)
                modsDir.listFiles()?.forEach { it.deleteRecursively() }
                profileName = tProfileNameField.getText()
                profileDir = File(profileRoot, "profile_$profileName")
                val newProfile = Profile(profileName, profileDir)
            } catch (e: IOException) {
                println(e.message)
                return false
            }

            val tablemanager = TableManager().AddMods(modsDir.toString())
            return true
        }
        else {
            // backup for safety of your current mods folder
            try {
                val backupmanager = BackupManager()
                if (backupmanager.backupMods(modsDir) == false) {
                    return false
                }
                val psf = ProfileSafety()
                    .verifyCreateProfile(modsDir, oldProfile.folder)
                modsDir.copyRecursively(profileDir)
                modsDir.listFiles()
                    ?.forEach { it.deleteRecursively() }
                profileName = tProfileNameField.getText()
                profileDir = File(profileRoot, "profile_$profileName")
                val newProfile = Profile(profileName, profileDir)
            } catch (e: IOException) {
                println(e.message)
                return false
            }

            val tablemanager = TableManager().AddMods(modsDir.toString())
            return true
        }

    }
}