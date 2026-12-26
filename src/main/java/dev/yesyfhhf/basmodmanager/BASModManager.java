/**
 *
 * @author lemondev
 */

// -------------------------
// Main Page Class
// -------------------------

package dev.yesyfhhf.basmodmanager;

import com.formdev.flatlaf.intellijthemes.FlatArcDarkOrangeIJTheme;
import dev.yesyfhhf.basmodmanager.Objects.Mod;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import dev.yesyfhhf.basmodmanager.Services.DirManager;

public class BASModManager extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(BASModManager.class.getName());
    
    public static String sHome = System.getProperty("user.home");
        
    public static File fManagerDir = new File(sHome, "BASModManager");
    public static File fDirectoryFile = new File(fManagerDir, "BASModDir.txt");

    public BASModManager() {
        initComponents();
        
        new DirManager().loadDir();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();
        tDirTextField = new javax.swing.JTextField();
        jMenuBar1 = new javax.swing.JMenuBar();
        fileMenu = new javax.swing.JMenu();
        mSaveMenu = new javax.swing.JMenuItem();
        editMenu = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jList1.setModel(new javax.swing.DefaultListModel<Mod>());
        jScrollPane1.setViewportView(jList1);

        tDirTextField.setText("B&S Mods Directory (put your mods dir in here)");
        tDirTextField.addActionListener(this::tDirTextFieldActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tDirTextField, javax.swing.GroupLayout.DEFAULT_SIZE, 339, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 534, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 278, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 249, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tDirTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        fileMenu.setText("File");

        mSaveMenu.setText("Save Mod Directory");
        mSaveMenu.addActionListener(this::mSaveMenuActionPerformed);
        fileMenu.add(mSaveMenu);

        jMenuBar1.add(fileMenu);

        editMenu.setText("Edit");
        jMenuBar1.add(editMenu);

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

    private void tDirTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tDirTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tDirTextFieldActionPerformed

    // Save menu pressed thingy
    private void mSaveMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mSaveMenuActionPerformed
        
        try(FileWriter writer = new FileWriter(fDirectoryFile)) {
            writer.write(tDirTextField.getText());
        } catch (IOException ex) {
            System.getLogger(BASModManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_mSaveMenuActionPerformed

    public static void main(String args[]) {
        // if you want to change your theme, import a different one at the top and change FlatArcDarkOrangeIJTheme to something else
        // note the border colors are set to match the theme so be careful when changing themes
        FlatArcDarkOrangeIJTheme.setup();
        
        java.awt.EventQueue.invokeLater(() -> new BASModManager().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenu editMenu;
    private javax.swing.JMenu fileMenu;
    private javax.swing.JList<Mod> jList1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JMenuItem mSaveMenu;
    public static javax.swing.JTextField tDirTextField;
    // End of variables declaration//GEN-END:variables
}
