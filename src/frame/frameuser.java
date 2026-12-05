package frame;

import crud.crud;
import javax.swing.JOptionPane;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class frameuser extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frameuser.class.getName());
    private crud Perintah;

    public frameuser() {
        initComponents();
        this.setLocationRelativeTo(null);
        Perintah = new crud();
        tampilDataUser();
    }

    private void tampilDataUser() {
        try {
            DefaultTableModel modelUser = new DefaultTableModel();
            modelUser.addColumn("Id User");
            modelUser.addColumn("Nama");
            modelUser.addColumn("Email");
            modelUser.addColumn("Password");
            modelUser.addColumn("Role");

            Statement tampilData = Perintah.koneksidb.createStatement();
            ResultSet barisData = tampilData.executeQuery("SELECT * FROM `user`");
            while (barisData.next()) {
                Object[] isiBaris = {
                    barisData.getString("id_user"),
                    barisData.getString("name"),
                    barisData.getString("email"),
                    barisData.getString("password"),
                    barisData.getString("role"),
                };
                modelUser.addRow(isiBaris);
            }

            TableUser.setModel(modelUser);
        } catch (Exception e) {
        }
    }

    private void bersihkanForm() {
        TxtIdUser.setText(null);
        TxtName.setText(null);
        TxtEmail.setText(null);
        TxtPassword.setText(null);
        TxtRole.setText(null);
        TxtIdUser.requestFocus();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabelJudul = new javax.swing.JLabel();
        LblIdUser = new javax.swing.JLabel();
        TxtIdUser = new javax.swing.JTextField();
        LblName = new javax.swing.JLabel();
        TxtName = new javax.swing.JTextField();
        LblEmail = new javax.swing.JLabel();
        TxtEmail = new javax.swing.JTextField();
        LblPassword = new javax.swing.JLabel();
        TxtPassword = new javax.swing.JTextField();
        LblRole = new javax.swing.JLabel();
        TxtRole = new javax.swing.JTextField();
        BtnSimpan = new javax.swing.JToggleButton();
        BtnUbah = new javax.swing.JToggleButton();
        BtnHapus = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        TableUser = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Frame User");

        jLabelJudul.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabelJudul.setText("Frame User");

        LblIdUser.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblIdUser.setText("Id User");

        TxtIdUser.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        TxtIdUser.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                TxtIdUserKeyReleased(evt);
            }
        });

        LblName.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblName.setText("Nama");

        TxtName.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblEmail.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblEmail.setText("Email");

        TxtEmail.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblPassword.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblPassword.setText("Password");

        TxtPassword.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblRole.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblRole.setText("Role");

        TxtRole.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        BtnSimpan.setText("SIMPAN");
        BtnSimpan.addActionListener(this::BtnSimpanActionPerformed);

        BtnUbah.setText("UBAH");
        BtnUbah.addActionListener(this::BtnUbahActionPerformed);

        BtnHapus.setText("HAPUS");
        BtnHapus.addActionListener(this::BtnHapusActionPerformed);

        TableUser.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        TableUser.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        TableUser.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TableUserMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(TableUser);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(30, 30, 30)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(LblIdUser)
                        .addComponent(LblName)
                        .addComponent(LblEmail)
                        .addComponent(LblPassword)
                        .addComponent(LblRole))
                    .addGap(20, 20, 20)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(TxtIdUser, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtName, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtEmail, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtPassword, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtRole, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE))
                    .addGap(30, 30, 30))
                .addGroup(layout.createSequentialGroup()
                    .addGap(30, 30, 30)
                    .addComponent(jLabelJudul))
                .addGroup(layout.createSequentialGroup()
                    .addGap(30, 30, 30)
                    .addComponent(BtnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(BtnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(BtnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 620, Short.MAX_VALUE)
                    .addContainerGap()));
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jLabelJudul)
                    .addGap(15, 15, 15)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblIdUser, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtIdUser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblName, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblRole, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtRole, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(BtnSimpan)
                        .addComponent(BtnUbah)
                        .addComponent(BtnHapus))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 170, Short.MAX_VALUE)
                    .addContainerGap()));

        pack();
    }// </editor-fold>//GEN-END:initComponents
    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        // TODO add your handling code here:
        try {
            if (TxtIdUser.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Id User Belum Diisi");
                TxtIdUser.requestFocus();
            }else if (TxtName.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Nama Belum Diisi");
                TxtName.requestFocus();
            }else if (TxtEmail.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Email Belum Diisi");
                TxtEmail.requestFocus();
            }else if (TxtPassword.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Password Belum Diisi");
                TxtPassword.requestFocus();
            }else if (TxtRole.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Role Belum Diisi");
                TxtRole.requestFocus();
            }else{
                int idUser = Integer.parseInt(TxtIdUser.getText().trim());
                String name = TxtName.getText().trim();
                String email = TxtEmail.getText().trim();
                String password = TxtPassword.getText().trim();
                String role = TxtRole.getText().trim();
                Perintah.simpanUser(idUser, name, email, password, role);
                if (Perintah.DUBLIKASIDATA==true){
                    TxtName.setText(Perintah.VAR_USER_NAME);
                    TxtEmail.setText(Perintah.VAR_USER_EMAIL);
                    TxtPassword.setText(Perintah.VAR_USER_PASSWORD);
                    TxtRole.setText(Perintah.VAR_USER_ROLE);
                }
                tampilDataUser();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnUbahActionPerformed
        // TODO add your handling code here:
        try {
            if (TxtIdUser.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Silahkan Pilih Data Terlebih Dahulu");
                TxtIdUser.requestFocus();
            } else {
                int idUser = Integer.parseInt(TxtIdUser.getText().trim());
                String name = TxtName.getText().trim();
                String email = TxtEmail.getText().trim();
                String password = TxtPassword.getText().trim();
                String role = TxtRole.getText().trim();
                Perintah.ubahUser(idUser, name, email, password, role);
                tampilDataUser();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_BtnUbahActionPerformed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        // TODO add your handling code here:
        try {
            if (TxtIdUser.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Silahkan Pilih Data Terlebih Dahulu");
                TxtIdUser.requestFocus();
            } else {
                int id = Integer.parseInt(TxtIdUser.getText().trim());
                Perintah.hapusUser(id);
                bersihkanForm();
                tampilDataUser();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_BtnHapusActionPerformed

    private void TxtIdUserKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxtIdUserKeyReleased
        // TODO add your handling code here:
        try {
            String cari = "SELECT * FROM `user` WHERE id_user=?";
            PreparedStatement cek = Perintah.koneksidb.prepareStatement(cari);
            cek.setString(1, TxtIdUser.getText().trim());
            ResultSet data = cek.executeQuery();
            if (data.next()) {
                TxtName.setText(data.getString("name"));
                TxtEmail.setText(data.getString("email"));
                TxtPassword.setText(data.getString("password"));
                TxtRole.setText(data.getString("role"));
            }
        } catch (Exception e) {
        }
    }//GEN-LAST:event_TxtIdUserKeyReleased

    private void TableUserMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TableUserMouseClicked
        // TODO add your handling code here:
        try {
            int baris = TableUser.getSelectedRow();

            Object v0 = TableUser.getValueAt(baris, 0);
            TxtIdUser.setText(v0 == null ? null : v0.toString());
            Object v1 = TableUser.getValueAt(baris, 1);
            TxtName.setText(v1 == null ? null : v1.toString());
            Object v2 = TableUser.getValueAt(baris, 2);
            TxtEmail.setText(v2 == null ? null : v2.toString());
            Object v3 = TableUser.getValueAt(baris, 3);
            TxtPassword.setText(v3 == null ? null : v3.toString());
            Object v4 = TableUser.getValueAt(baris, 4);
            TxtRole.setText(v4 == null ? null : v4.toString());
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }//GEN-LAST:event_TableUserMouseClicked

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new frameuser().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnHapus;
    private javax.swing.JLabel LblEmail;
    private javax.swing.JLabel LblIdUser;
    private javax.swing.JLabel LblName;
    private javax.swing.JLabel LblPassword;
    private javax.swing.JLabel LblRole;
    private javax.swing.JLabel jLabelJudul;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable TableUser;
    private javax.swing.JTextField TxtEmail;
    private javax.swing.JTextField TxtIdUser;
    private javax.swing.JTextField TxtName;
    private javax.swing.JTextField TxtPassword;
    private javax.swing.JTextField TxtRole;
    private javax.swing.JToggleButton BtnSimpan;
    private javax.swing.JToggleButton BtnUbah;
    // End of variables declaration//GEN-END:variables
}
