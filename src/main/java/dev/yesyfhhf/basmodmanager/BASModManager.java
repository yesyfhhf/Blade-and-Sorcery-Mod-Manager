/**
 *
 * @author lemondev
 */

// -------------------------
// Main Page Class
// I know my naming scheme is inconsistent, if you don't like it you can change it (:
// -------------------------

package dev.yesyfhhf.basmodmanager;

import com.formdev.flatlaf.intellijthemes.FlatArcDarkOrangeIJTheme;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import dev.yesyfhhf.basmodmanager.Services.*;

import java.nio.file.Files;
import java.nio.file.Paths;

public class BASModManager extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(BASModManager.class.getName());

    public static String sHome = System.getProperty("user.home");

    public static File fManagerDir = new File(sHome, "BASModManager");
    public static File fDirectoryFile = new File(fManagerDir, "BASModDir.txt");
    public static File fProfileDataFile = new File(fManagerDir, "CurrentProfile.txt");
    public static File fProfilePathFile = new File(fManagerDir, "CurrentProfilePath.txt");

    public static File fProfileNamesListFile = new File(fManagerDir, "ProfileNames.csv");
    public static final File fProfileDirsListFile = new File(fManagerDir, "ProfilePaths.csv");

    public static String profileName = "default";

    // variables for this class and this class only
    private File localModsPath;
    private ComboBoxManager comboManager = new ComboBoxManager();

    public BASModManager() {
        initComponents();

        if (fProfileDataFile.exists()) {
            try {
                profileName = Files.readString(fProfileDataFile.toPath()).trim();
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
        new DirManager().loadDir();
        localModsPath = new File(tDirTextField.getText());
        try {
            new ComboBoxManager().loadProfilesInComboBox();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        tDirTextField = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tModsList = new javax.swing.JTable();
        bApplyButton = new javax.swing.JButton();
        cProfileComboBox = new javax.swing.JComboBox<>();
        tProfileNameField = new javax.swing.JTextField();
        bCreateProfile = new javax.swing.JButton();
        bLoadProfile = new javax.swing.JButton();
        jMenuBar1 = new javax.swing.JMenuBar();
        fileMenu = new javax.swing.JMenu();
        mSaveMenu = new javax.swing.JMenuItem();
        mApplyChanges = new javax.swing.JMenuItem();
        backupMenu = new javax.swing.JMenu();
        mCreateBackup = new javax.swing.JMenuItem();
        mDeleteBackup = new javax.swing.JMenuItem();
        mLoadBackup = new javax.swing.JMenuItem();
        profilesMenu = new javax.swing.JMenu();
        mCreateProfile = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tDirTextField.setText("B&S Mods Directory (put your mods dir in here)");
        tDirTextField.addActionListener(this::tDirTextFieldActionPerformed);

        tModsList.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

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

        tProfileNameField.setText("Profile Name");

        bCreateProfile.setText("Create Profile");
        bCreateProfile.addActionListener(this::bCreateProfileActionPerformed);

        bLoadProfile.setText("Load Profile");
        bLoadProfile.addActionListener(this::bLoadProfileActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tDirTextField, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(tProfileNameField, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(bCreateProfile, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(bLoadProfile, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cProfileComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(bApplyButton, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 873, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tDirTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 471, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(bCreateProfile, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(tProfileNameField)
                        .addComponent(bLoadProfile, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(cProfileComboBox)
                        .addComponent(bApplyButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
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

        profilesMenu.setText("Profiles");

        mCreateProfile.setText("Create Profile");
        mCreateProfile.addActionListener(this::mCreateProfileActionPerformed);
        profilesMenu.add(mCreateProfile);

        jMenuBar1.add(profilesMenu);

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

    // when the load profile button is clicked
    private void bLoadProfileActionPerformed(java.awt.event.ActionEvent evt) {
        File path = new File(tDirTextField.getText());
        ProfileManager profilemanager = new ProfileManager();
        if (path.toString().isBlank() || !path.exists()) {
            tDirTextField.setText("Please enter a valid path");
        }
        else {
            if (!profilemanager.loadProfile(path)) {
                System.err.println("ERROR IN CREATING PROFILE");
            } else {
                try {
                    comboManager.loadProfilesInComboBox();
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
                IO.println("PROFILE CREATED SUCCESSFULLY");
            }
        }
    }

    // when the create profile button is pressed
    private void bCreateProfileActionPerformed(java.awt.event.ActionEvent evt) {
        File path = new File(tDirTextField.getText());
        ProfileManager profilemanager = new ProfileManager();
        if (path.toString().isBlank() || !path.exists()) {
            tDirTextField.setText("Please enter a valid path");
        }
        else {
            if (!profilemanager.createProfile(path)) {
                System.err.println("ERROR IN CREATING PROFILE");
            } else {
                try {
                    comboManager.loadProfilesInComboBox();
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
                IO.println("PROFILE CREATED SUCCESSFULLY");
            }
        }
    }

    // when the create profile menu button is clicked
    private void mCreateProfileActionPerformed(java.awt.event.ActionEvent evt) {
        File path = new File(tDirTextField.getText());
        ProfileManager profilemanager = new ProfileManager();
        if (path.toString().isBlank() || !path.exists()) {
            tDirTextField.setText("Please enter a valid path");
        }
        else {
            if (!profilemanager.createProfile(path)) {
                System.err.println("ERROR IN CREATING PROFILE");
            } else {
                try {
                    comboManager.loadProfilesInComboBox();
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }

    // when the load backup button is clicked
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

    // when the delete backup menu button is clicked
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

    // when the menu button for apply changes is clicked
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

    // when the create backup button is pressed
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
    private javax.swing.JButton bCreateProfile;
    private javax.swing.JButton bLoadProfile;
    private javax.swing.JMenu backupMenu;
    public static javax.swing.JComboBox<String> cProfileComboBox;
    private javax.swing.JMenu fileMenu;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JMenuItem mApplyChanges;
    private javax.swing.JMenuItem mCreateBackup;
    private javax.swing.JMenuItem mCreateProfile;
    private javax.swing.JMenuItem mDeleteBackup;
    private javax.swing.JMenuItem mLoadBackup;
    private javax.swing.JMenuItem mSaveMenu;
    private javax.swing.JMenu profilesMenu;
    public static javax.swing.JTextField tDirTextField;
    public static javax.swing.JTable tModsList;
    public static javax.swing.JTextField tProfileNameField;
    // End of variables declaration//GEN-END:variables
}
