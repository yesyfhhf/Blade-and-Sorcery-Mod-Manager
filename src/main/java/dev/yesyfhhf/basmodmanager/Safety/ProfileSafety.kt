package dev.yesyfhhf.basmodmanager.Safety

import dev.yesyfhhf.basmodmanager.Services.ProfileManager
import java.io.File
import kotlin.io.walk

class ProfileSafety {
    // makes sure the copying succeeded and that it didn't fail midway through, should be enough for this check
    // I know the name for this method sucks, bite me
    public fun verifyLoadCurrentProfile(modsDir: File, profileDir: File): Boolean {
        val modsDirSize: Long = modsDir.walk().filter { it.isFile }.sumOf { it.length() }
        val profileDirSize: Long = profileDir.walk().filter { it.isFile }.sumOf { it.length() }

        if (!modsDir.isDirectory || !profileDir.isDirectory) {
            return false
        }
        else {
            if (!modsDir.exists() || !profileDir.exists()) {
                return false
            }
            else {
                if (modsDirSize != profileDirSize) {
                    return false
                }
                else {
                    return true
                }
            }
        }
    }
}