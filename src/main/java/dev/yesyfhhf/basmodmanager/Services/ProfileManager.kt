/**
 *
 * @author yesyfhhf
 */

/*

This class has methods for profile management

 */

package dev.yesyfhhf.basmodmanager.Services

import dev.yesyfhhf.basmodmanager.BASModManager.cProfileComboBox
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

    private val safetyChecker = ProfileSafety()

    // method to create profile
    fun createProfile(modsDir: File): Boolean {
        if (!modsDir.isDirectory) {
            return false
        }
        val newName = tProfileNameField.getText().trim()
        // make sure the path is valid
        if (tProfileNameField.getText().isBlank() || tProfileNameField.getText().isEmpty() || newName.equals(profileName) || File(profileRoot, "profile_$newName").exists()) {
            return false
        }
        else {
            try {
                // clear and replace the profile folder
                profileDir.deleteRecursively()
                modsDir.copyRecursively(profileDir)

                // verify it worked properly
                if (!safetyChecker.verifyLoadCurrentProfile(modsDir, profileDir)) {
                    profileDir.deleteRecursively()
                    return false
                }
                else {
                    // clear all of the mods in the mods folder
                    modsDir.listFiles()?.forEach { it.deleteRecursively() }
                    // actually create the profile
                    profileName = newName
                    profileDir.mkdirs()
                }
            } catch (e: IOException) {
                profileDir.deleteRecursively()
                println(e.message)
                return false
            }
        }

        try {
            ProfileWriter().writeCurrentProfile()
        } catch (e: IOException) {
            println(e.message)
            return false
        }
        val tablemanager = TableManager()
            .AddMods(modsDir.toString())
        return true
    }

    // method to load the selected profile
    fun loadProfile(modsDir: File): Boolean {
        if (!modsDir.isDirectory) {
            return false
        }
        // replace the profile folder
        profileDir.deleteRecursively()
        modsDir.copyRecursively(profileDir)

        // verify the previous 2 lines actually worked
        if (!safetyChecker.verifyLoadCurrentProfile(modsDir, profileDir)) {
            profileDir.deleteRecursively()
            return false
        }
        else {
            // clear the mods folder
            modsDir.listFiles()?.forEach { it.deleteRecursively() }
            // actually load the profile
            profileName = cProfileComboBox.getSelectedItem().toString()
            profileDir.copyRecursively(modsDir)

            // make sure the profile actually loaded
            // if it does load the user gets a cookie :D
            if (!safetyChecker.verifyLoadCurrentProfile(modsDir, profileDir)) {
                modsDir.listFiles()?.forEach { it.deleteRecursively() }
                return false
            }
            else {
                try {
                    ProfileWriter().writeCurrentProfile()
                } catch (e: IOException) {
                    println(e.message)
                }
                val tablemanager = TableManager()
                    .AddMods(modsDir.toString())
                return true
            }
        }
    }
}
