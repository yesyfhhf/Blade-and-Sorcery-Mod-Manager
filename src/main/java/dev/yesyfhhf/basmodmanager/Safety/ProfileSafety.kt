package dev.yesyfhhf.basmodmanager.Safety

import dev.yesyfhhf.basmodmanager.Services.ProfileManager
import java.io.File
import kotlin.io.walk

class ProfileSafety {
    public fun verifyCreateProfile(source: File, copy: File): Boolean {
        val profileManager = ProfileManager()

        val sourceSize: Long = source.walk().filter { it.isFile }.sumOf { it.length() }
        val copySize: Long = copy.walk().filter { it.isFile }.sumOf { it.length() }

        if (sourceSize == copySize) {
            return true
        }
        else {
            return false
        }
    }
}