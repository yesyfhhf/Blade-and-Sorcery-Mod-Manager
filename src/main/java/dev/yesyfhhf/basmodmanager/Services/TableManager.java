/**
 *
 * @author yesyfhhf
 */

/*
This class has methods to manage the table, written in Java instead of Kotlin because i'm a lazy bum
*/

package dev.yesyfhhf.basmodmanager.Services;

import static dev.yesyfhhf.basmodmanager.BASModManager.tModsList;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Stream;
import javax.swing.table.DefaultTableModel;

public class TableManager {
    public void AddMods(String dir) throws IOException {
        DefaultTableModel model = (DefaultTableModel) tModsList.getModel();
        // get all of the directories in the mods folder
        try (Stream<Path> fileStream = Files.list(Paths.get(dir))) {
            List<Path> pathList = fileStream
                    .filter(Files::isDirectory)
                    .sorted()
                    .toList();

            model.setRowCount(0);

            // iterate over them and add to the list
            for (int i = 0; i < pathList.size(); i++) {
                // remove the extension so it doesn't show up in your list
                if (!pathList.get(i).getFileName().toString().endsWith(".basdisabled")) {
                    model.addRow(new Object[] { false, pathList.get(i).getFileName().toString() });
                } else {
                    String name = pathList.get(i).getFileName().toString();
                    
                    name = name.substring(0, name.length() - ".basdisabled".length());
                    model.addRow(new Object[] { false, name });
                    model.setValueAt(true, i, 0);
                }

            }
        }
        System.out.println("Adding Successful!");
    }
   
}
