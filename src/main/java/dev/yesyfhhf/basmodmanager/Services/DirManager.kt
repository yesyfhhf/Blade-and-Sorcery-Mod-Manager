/**
 *
 * @author yesyfhhf
 */

/*

class to manage the directory

 */

package dev.yesyfhhf.basmodmanager.Services

import dev.yesyfhhf.basmodmanager.BASModManager.fDirectoryFile
import dev.yesyfhhf.basmodmanager.BASModManager.tDirTextField
import dev.yesyfhhf.basmodmanager.Services.TableManager
import java.nio.file.Files

class DirManager {
    public var modsPath: String = ""
    
    // load the directory and call AddMods
    fun loadDir() {
        if (fDirectoryFile.exists()) {
            modsPath =  Files.readString(fDirectoryFile.toPath())
            tDirTextField.setText(modsPath)
            
            val table = TableManager()
            table.AddMods(modsPath)
        }
        else {
            tDirTextField.setText("B&S Mods Directory (put your mods dir in here)")
        }
    }
}
