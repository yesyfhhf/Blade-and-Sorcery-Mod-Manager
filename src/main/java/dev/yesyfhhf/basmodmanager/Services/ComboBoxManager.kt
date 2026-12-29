package dev.yesyfhhf.basmodmanager.Services

import java.io.File
import java.io.IOException
import dev.yesyfhhf.basmodmanager.BASModManager.cProfileComboBox
import dev.yesyfhhf.basmodmanager.BASModManager.profileName

class ComboBoxManager {
    @Throws(IOException::class)
    fun loadProfilesInComboBox() {
        try {
            val profileManager = ProfileManager()

            val defaultProfileDir: File = File(profileManager.profileRoot, "profile_default")
            defaultProfileDir.mkdirs()

            val profRoot = profileManager.profileRoot

            cProfileComboBox.removeAllItems()
            val profilesList: List<File> =
                profRoot.listFiles()?.filter { it.isDirectory }?.filter { it.name.startsWith("profile_") }
                    ?.sortedBy { it.name }?.toList() ?: emptyList()
            profilesList?.forEach { cProfileComboBox.addItem(it.name.removePrefix("profile_")) }
            cProfileComboBox.setSelectedItem(profileName)
        } catch (e: IOException) {
            println(e.message)
        }
    }
}