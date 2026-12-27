/**
 *
 * @author yesyfhhf
 */

/*
This class has methods to manage the mods with enabling and disabling, written in Java instead of Kotlin because i'm a lazy bum

    note for people modifying this file:
    The continue statements are redundant and I am aware of that, please don't remove them for my own sanity
    thank you (:
*/

package dev.yesyfhhf.basmodmanager.Services;

import static dev.yesyfhhf.basmodmanager.BASModManager.tModsList;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Stream;

public class ModManager {
        public void applyChanges(String dir) throws IOException {
        // get all of your mods in your path
        try (Stream<Path> fileStream = Files.list(Paths.get(dir))) {
            List<Path> pathList = fileStream
                    .filter(Files::isDirectory)
                    .sorted()
                    .toList();
        
        // iterate over every mod
        for (int i = 0; i < pathList.size(); i++) {
           // check if the mod does not have the extension and the mod is listed as disabled
            if (!pathList.get(i).toString().endsWith(".basdisabled") && (Boolean) tModsList.getValueAt(i, 0) == true) {
               // add the file extension to the mod
               String originalName = pathList.get(i).getFileName().toString();
               String fileName = pathList.get(i).getFileName().toString() + ".basdisabled";
               try {
                   disableManifest(dir, originalName);
               } catch (IOException e) {
                   System.out.println(originalName + " " + e.getMessage());
               }
               
               Path source = Paths.get(dir, originalName);
               Path target = Paths.get(dir, fileName);
               try {
                   Files.move(source, target);
               } catch (IOException e) {
                   System.out.println(originalName + " " + e.getMessage());
                   continue;
               }
           }
           // check if the mod has the extension and is not disabled
           else if (pathList.get(i).toString().endsWith(".basdisabled") && (Boolean) tModsList.getValueAt(i, 0) == false) {
               // remove the extension from your mod's name
               String originalName = pathList.get(i).getFileName().toString();
               String fileName = pathList.get(i).getFileName().toString();
               fileName = fileName.substring(0, fileName.length() - ".basdisabled".length());
               try {
                   enableManifest(dir, originalName);
               } catch (IOException e) {
                   System.out.println(originalName + " " + e.getMessage());
               }
               
               Path source = Paths.get(dir, originalName);
               Path target = Paths.get(dir, fileName);
               try {
                   Files.move(source, target);
               } catch (IOException e) {
                   System.out.println("FILE MOVE FAILED, PLEASE CHECK YOUR PATH");
                   continue;
               }
           }
           // check if the mod doesn't end with the extension and is not disabled
           else if (!pathList.get(i).toString().endsWith(".basdisabled") && (Boolean) tModsList.getValueAt(i, 0) == false) {
               continue;
           }
           
        }
    }
        new TableManager().AddMods(dir);
    }
    
    public void disableManifest(String dir, String modName) throws IOException {
        Path manifest = Paths.get(dir, modName, "manifest.json");
        String newName = "manifest.json.basdisabled";
        
        if (Files.exists(manifest)) {
            Path target = Paths.get(dir, modName, newName);
            Files.move(manifest, target);
        }
    }
    
    public void enableManifest(String dir, String modName) throws IOException {
        Path manifest = Paths.get(dir, modName, "manifest.json.basdisabled");
        String newName = "manifest.json";
        
        if (Files.exists(manifest)) {
            Path target = Paths.get(dir, modName, newName);
            Files.move(manifest, target);
        }
    }
}
