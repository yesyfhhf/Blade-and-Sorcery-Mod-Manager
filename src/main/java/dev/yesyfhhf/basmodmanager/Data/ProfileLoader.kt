package dev.yesyfhhf.basmodmanager.Data

import dev.yesyfhhf.basmodmanager.BASModManager.fProfileDataFile
import dev.yesyfhhf.basmodmanager.BASModManager.fProfilePathFile
import dev.yesyfhhf.basmodmanager.BASModManager.profileName
import dev.yesyfhhf.basmodmanager.Safety.ProfileSafety
import dev.yesyfhhf.basmodmanager.Services.ProfileManager
import dev.yesyfhhf.basmodmanager.Services.TableManager
import java.io.File

class ProfileLoader {
    fun loadCurrentProfile(modsDir: File): Boolean {
        if (!modsDir.isDirectory) {
            return false
        } else {
            if (!fProfileDataFile.exists()) {
                ProfileWriter().writeCurrentProfile()
            }
            profileName = fProfileDataFile.readText()
            val profileManager = ProfileManager()

            if (modsDir.exists()) {
                modsDir.deleteRecursively()
                modsDir.mkdirs()

                val targetDir = profileManager.profileDir

                targetDir.copyRecursively(modsDir)
                val profileSafety = ProfileSafety()
                if (!profileSafety.verifyLoadCurrentProfile(modsDir, targetDir)) {
                    modsDir.deleteRecursively()
                    modsDir.mkdirs()
                    error("LOADING FAILED, ONE OF THE MODS WAS IMPARTIALLY COPIED, PLEASE TRY AGAIN")
                }
                else {
                    val tableManager = TableManager()
                        .AddMods(modsDir.toString())
                    println("Profile loaded successfully!")
                    return true
                }
            }
            else {
                return false
            }
        }
    }
}