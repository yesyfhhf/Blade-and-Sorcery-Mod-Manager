package dev.yesyfhhf.basmodmanager.Services

import dev.yesyfhhf.basmodmanager.BASModManager.fDirectoryFile
import dev.yesyfhhf.basmodmanager.BASModManager.tDirTextField
import java.nio.file.Files

class DirManager {
    fun loadDir() {
        if (fDirectoryFile.exists()) {
            val content: String = Files.readString(fDirectoryFile.toPath())
            tDirTextField.setText(content)
        }
        else {
            tDirTextField.setText("B&S Mods Directory (put your mods dir in here)")
        }
    }
}
