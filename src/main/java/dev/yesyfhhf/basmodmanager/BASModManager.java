/**
 *
 * @author lemondev
 */

// -------------------------
// Main Page Class
// -------------------------

package dev.yesyfhhf.basmodmanager;

import com.formdev.flatlaf.intellijthemes.FlatArcDarkOrangeIJTheme;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import dev.yesyfhhf.basmodmanager.Services.BackupManager;
import dev.yesyfhhf.basmodmanager.Services.DirManager;
import dev.yesyfhhf.basmodmanager.Services.ModManager;
import dev.yesyfhhf.basmodmanager.Services.TableManager;
import java.lang.System.Logger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class BASModManager extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(BASModManager.class.getName());
    
    public static String sHome = System.getProperty("user.home");
        
    public static File fManagerDir = new File(sHome, "BASModManager");
    public static File fDirectoryFile = new File(fManagerDir, "BASModDir.txt");
    
    public static String profileName = "default";

    public BASModManager() {
        initComponents();
        
        new DirManager().loadDir();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        tDirTextField = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tModsList = new javax.swing.JTable();
        bApplyButton = new javax.swing.JButton();
        jMenuBar1 = new javax.swing.JMenuBar();
        fileMenu = new javax.swing.JMenu();
        mSaveMenu = new javax.swing.JMenuItem();
        mApplyChanges = new javax.swing.JMenuItem();
        backupMenu = new javax.swing.JMenu();
        mCreateBackup = new javax.swing.JMenuItem();
        mDeleteBackup = new javax.swing.JMenuItem();
        mLoadBackup = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tDirTextField.setText("B&S Mods Directory (put your mods dir in here)");
        tDirTextField.addActionListener(this::tDirTextFieldActionPerformed);

        tModsList.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Disabled", "Mod"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                true, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tModsList);

        bApplyButton.setText("Apply");
        bApplyButton.addActionListener(this::bApplyButtonActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(tDirTextField, javax.swing.GroupLayout.DEFAULT_SIZE, 339, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 528, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(bApplyButton)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 263, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tDirTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(bApplyButton)
                .addContainerGap(228, Short.MAX_VALUE))
        );

        fileMenu.setText("File");

        mSaveMenu.setText("Save Mod Directory");
        mSaveMenu.addActionListener(this::mSaveMenuActionPerformed);
        fileMenu.add(mSaveMenu);

        mApplyChanges.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_S, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mApplyChanges.setText("Apply Changes");
        mApplyChanges.addActionListener(this::mApplyChangesActionPerformed);
        fileMenu.add(mApplyChanges);

        jMenuBar1.add(fileMenu);

        backupMenu.setText("Backups");

        mCreateBackup.setText("Create Mod Backup");
        mCreateBackup.addActionListener(this::mCreateBackupActionPerformed);
        backupMenu.add(mCreateBackup);

        mDeleteBackup.setText("Delete Mod Backup");
        mDeleteBackup.addActionListener(this::mDeleteBackupActionPerformed);
        backupMenu.add(mDeleteBackup);

        mLoadBackup.setText("Load Backup");
        mLoadBackup.addActionListener(this::mLoadBackupActionPerformed);
        backupMenu.add(mLoadBackup);

        jMenuBar1.add(backupMenu);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void mLoadBackupActionPerformed(java.awt.event.ActionEvent evt) {
        File path = new File(tDirTextField.getText());
        BackupManager backupManager = new BackupManager();
        if (path.toString().isBlank() || !path.exists()) {
            tDirTextField.setText("Please enter a valid path");
        }
        else {
            try {
                backupManager.loadBackup(path);
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void mDeleteBackupActionPerformed(java.awt.event.ActionEvent evt) {
        File path = new File(tDirTextField.getText());
        BackupManager backupManager = new BackupManager();
        if (path.toString().isBlank() || !path.exists()) {
            tDirTextField.setText("Please enter a valid path");
        }
        else {
            try {
                backupManager.deleteBackup(path);
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // Save menu pressed thingy
    private void mSaveMenuActionPerformed(java.awt.event.ActionEvent evt) {
        if (!fManagerDir.exists() && !fManagerDir.mkdirs()) {
            System.out.println("FAILED TO CREATE DIRECTORY; PLEASE CHECK YOUR FILESYSTEM");
            return;
        }
        
        try(FileWriter writer = new FileWriter(fDirectoryFile)) {
            writer.write(tDirTextField.getText());
        } catch (IOException ex) {
            System.getLogger(BASModManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    // when apply button is pressed
    private void bApplyButtonActionPerformed(java.awt.event.ActionEvent evt) {
        String path = tDirTextField.getText();
        ModManager modmanager = new ModManager();
        if (path.isBlank() || !Files.isDirectory(Paths.get(path))) {
            tDirTextField.setText("Please enter a valid path");
        }
        else {
            try {
                modmanager.applyChanges(path);
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void mApplyChangesActionPerformed(java.awt.event.ActionEvent evt) {
        String path = tDirTextField.getText();
        ModManager modmanager = new ModManager();
        if (path.isBlank() || !Files.isDirectory(Paths.get(path))) {
            tDirTextField.setText("Please enter a valid path");
        }
        else {
            try {
                modmanager.applyChanges(path);
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void tDirTextFieldActionPerformed(java.awt.event.ActionEvent evt) {
        // netbeans forced me to have this method
        // feel free to ignore or delete this method, and it's action handler
    }

    private void mCreateBackupActionPerformed(java.awt.event.ActionEvent evt) {
        File path = new File(tDirTextField.getText());
        BackupManager backupManager = new BackupManager();
        if (path.toString().isBlank() || !path.exists()) {
            tDirTextField.setText("Please enter a valid path");
        }
        else {
            try {
                backupManager.backupMods(path);
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static void main(String args[]) {
        // if you want to change your theme, import a different one at the top and change FlatArcDarkOrangeIJTheme to something else
        // note the border colors are set to match the theme so be careful when changing themes
        FlatArcDarkOrangeIJTheme.setup();
        
        java.awt.EventQueue.invokeLater(() -> new BASModManager().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bApplyButton;
    private javax.swing.JMenu backupMenu;
    private javax.swing.JMenu fileMenu;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JMenuItem mApplyChanges;
    private javax.swing.JMenuItem mCreateBackup;
    private javax.swing.JMenuItem mDeleteBackup;
    private javax.swing.JMenuItem mLoadBackup;
    private javax.swing.JMenuItem mSaveMenu;
    public static javax.swing.JTextField tDirTextField;
    public static javax.swing.JTable tModsList;
    // End of variables declaration//GEN-END:variables
}
