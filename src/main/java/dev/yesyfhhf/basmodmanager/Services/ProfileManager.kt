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
import dev.yesyfhhf.basmodmanager.Data.ProfileWriter
import dev.yesyfhhf.basmodmanager.Safety.ProfileSafety
import java.io.File
import java.io.IOException

class ProfileManager {
    // root folder value
    public val profileRoot: File
        get() = File(fManagerDir, "profiles")

    // profile folder value
    public val profileDir: File get() = File(profileRoot, "profile_$profileName")

    // method to create profile
    fun createProfile(modsDir: File): Boolean {
        if (!modsDir.isDirectory) {
            return false
        }

        profileName = tProfileNameField.text.trim()
        if (profileName.isEmpty()) {
            return false
        }

        // delete the mods inside the mods folder and then recreate the mods folder (since delete recursively deletes modsDir too)
        modsDir.deleteRecursively()
        modsDir.mkdirs()
    1
        // make the profile dir
        val targetProfileDir = profileDir
        targetProfileDir.mkdirs()

        val profileSafety = ProfileSafety()
        // run the safety check
        if (!profileSafety.verifyCreateProfile(modsDir, targetProfileDir)) {
            error("1-3 SAFETY CHECK FAILED")
        }

        ProfileWriter().writeCurrentProfile()
        val tablemanager = TableManager()
            .AddMods(modsDir.toString())
        return true
    }
}
