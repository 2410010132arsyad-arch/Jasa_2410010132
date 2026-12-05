package frame;

import crud.crud;
import javax.swing.JOptionPane;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class framebranch extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(framebranch.class.getName());
    private crud Perintah;

    public framebranch() {
        initComponents();
        this.setLocationRelativeTo(null);
        Perintah = new crud();
        tampilDataBranch();
    }

    private void tampilDataBranch() {
        try {
            DefaultTableModel modelBranch = new DefaultTableModel();
            modelBranch.addColumn("Id Branch");
            modelBranch.addColumn("Nama Branch");
            modelBranch.addColumn("Alamat");
            modelBranch.addColumn("Latitude");
            modelBranch.addColumn("Longitude");
            modelBranch.addColumn("Id Store");

            Statement tampilData = Perintah.koneksidb.createStatement();
            ResultSet barisData = tampilData.executeQuery("SELECT * FROM `branch`");
            while (barisData.next()) {
                Object[] isiBaris = {
                    barisData.getString("id_branch"),
                    barisData.getString("name"),
                    barisData.getString("address"),
                    barisData.getString("latitude"),
                    barisData.getString("longitude"),
                    barisData.getString("id_store"),
                };
                modelBranch.addRow(isiBaris);
            }

            TableBranch.setModel(modelBranch);
        } catch (Exception e) {
        }
    }

    private void bersihkanForm() {
        TxtIdBranch.setText(null);
        TxtName.setText(null);
        TxtAddress.setText(null);
        TxtLatitude.setText(null);
        TxtLongitude.setText(null);
        TxtIdStore.setText(null);
        TxtIdBranch.requestFocus();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabelJudul = new javax.swing.JLabel();
        LblIdBranch = new javax.swing.JLabel();
        TxtIdBranch = new javax.swing.JTextField();
        LblName = new javax.swing.JLabel();
        TxtName = new javax.swing.JTextField();
        LblAddress = new javax.swing.JLabel();
        TxtAddress = new javax.swing.JTextField();
        LblLatitude = new javax.swing.JLabel();
        TxtLatitude = new javax.swing.JTextField();
        LblLongitude = new javax.swing.JLabel();
        TxtLongitude = new javax.swing.JTextField();
        LblIdStore = new javax.swing.JLabel();
        TxtIdStore = new javax.swing.JTextField();
        BtnSimpan = new javax.swing.JToggleButton();
        BtnUbah = new javax.swing.JToggleButton();
        BtnHapus = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        TableBranch = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Frame Branch");

        jLabelJudul.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabelJudul.setText("Frame Branch");

        LblIdBranch.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblIdBranch.setText("Id Branch");

        TxtIdBranch.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        TxtIdBranch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                TxtIdBranchKeyReleased(evt);
            }
        });

        LblName.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblName.setText("Nama Branch");

        TxtName.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblAddress.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblAddress.setText("Alamat");

        TxtAddress.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblLatitude.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblLatitude.setText("Latitude");

        TxtLatitude.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblLongitude.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblLongitude.setText("Longitude");

        TxtLongitude.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblIdStore.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblIdStore.setText("Id Store");

        TxtIdStore.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        BtnSimpan.setText("SIMPAN");
        BtnSimpan.addActionListener(this::BtnSimpanActionPerformed);

        BtnUbah.setText("UBAH");
        BtnUbah.addActionListener(this::BtnUbahActionPerformed);

        BtnHapus.setText("HAPUS");
        BtnHapus.addActionListener(this::BtnHapusActionPerformed);

        TableBranch.setModel(new javax.swing.table.DefaultTableModel(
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
        TableBranch.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        TableBranch.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TableBranchMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(TableBranch);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(30, 30, 30)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(LblIdBranch)
                        .addComponent(LblName)
                        .addComponent(LblAddress)
                        .addComponent(LblLatitude)
                        .addComponent(LblLongitude)
                        .addComponent(LblIdStore))
                    .addGap(20, 20, 20)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(TxtIdBranch, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtName, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtAddress, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtLatitude, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtLongitude, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtIdStore, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE))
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
                        .addComponent(LblIdBranch, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtIdBranch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblName, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtAddress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblLatitude, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtLatitude, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblLongitude, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtLongitude, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblIdStore, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtIdStore, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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
            if (TxtIdBranch.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Id Branch Belum Diisi");
                TxtIdBranch.requestFocus();
            }else if (TxtName.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Nama Branch Belum Diisi");
                TxtName.requestFocus();
            }else if (TxtAddress.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Alamat Belum Diisi");
                TxtAddress.requestFocus();
            }else if (TxtIdStore.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Id Store Belum Diisi");
                TxtIdStore.requestFocus();
            }else{
                int idBranch = Integer.parseInt(TxtIdBranch.getText().trim());
                String name = TxtName.getText().trim();
                String address = TxtAddress.getText().trim();
                String latitude = TxtLatitude.getText().trim();
                String longitude = TxtLongitude.getText().trim();
                int idStore = Integer.parseInt(TxtIdStore.getText().trim());
                Perintah.simpanBranch(idBranch, name, address, latitude, longitude, idStore);
                if (Perintah.DUBLIKASIDATA==true){
                    TxtName.setText(Perintah.VAR_BRANCH_NAME);
                    TxtAddress.setText(Perintah.VAR_BRANCH_ADDRESS);
                    TxtLatitude.setText(Perintah.VAR_BRANCH_LATITUDE);
                    TxtLongitude.setText(Perintah.VAR_BRANCH_LONGITUDE);
                    TxtIdStore.setText(Perintah.VAR_BRANCH_ID_STORE);
                }
                tampilDataBranch();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnUbahActionPerformed
        // TODO add your handling code here:
        try {
            if (TxtIdBranch.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Silahkan Pilih Data Terlebih Dahulu");
                TxtIdBranch.requestFocus();
            } else {
                int idBranch = Integer.parseInt(TxtIdBranch.getText().trim());
                String name = TxtName.getText().trim();
                String address = TxtAddress.getText().trim();
                String latitude = TxtLatitude.getText().trim();
                String longitude = TxtLongitude.getText().trim();
                int idStore = Integer.parseInt(TxtIdStore.getText().trim());
                Perintah.ubahBranch(idBranch, name, address, latitude, longitude, idStore);
                tampilDataBranch();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_BtnUbahActionPerformed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        // TODO add your handling code here:
        try {
            if (TxtIdBranch.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Silahkan Pilih Data Terlebih Dahulu");
                TxtIdBranch.requestFocus();
            } else {
                int id = Integer.parseInt(TxtIdBranch.getText().trim());
                Perintah.hapusBranch(id);
                bersihkanForm();
                tampilDataBranch();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_BtnHapusActionPerformed

    private void TxtIdBranchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxtIdBranchKeyReleased
        // TODO add your handling code here:
        try {
            String cari = "SELECT * FROM `branch` WHERE id_branch=?";
            PreparedStatement cek = Perintah.koneksidb.prepareStatement(cari);
            cek.setString(1, TxtIdBranch.getText().trim());
            ResultSet data = cek.executeQuery();
            if (data.next()) {
                TxtName.setText(data.getString("name"));
                TxtAddress.setText(data.getString("address"));
                TxtLatitude.setText(data.getString("latitude"));
                TxtLongitude.setText(data.getString("longitude"));
                TxtIdStore.setText(data.getString("id_store"));
            }
        } catch (Exception e) {
        }
    }//GEN-LAST:event_TxtIdBranchKeyReleased

    private void TableBranchMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TableBranchMouseClicked
        // TODO add your handling code here:
        try {
            int baris = TableBranch.getSelectedRow();

            Object v0 = TableBranch.getValueAt(baris, 0);
            TxtIdBranch.setText(v0 == null ? null : v0.toString());
            Object v1 = TableBranch.getValueAt(baris, 1);
            TxtName.setText(v1 == null ? null : v1.toString());
            Object v2 = TableBranch.getValueAt(baris, 2);
            TxtAddress.setText(v2 == null ? null : v2.toString());
            Object v3 = TableBranch.getValueAt(baris, 3);
            TxtLatitude.setText(v3 == null ? null : v3.toString());
            Object v4 = TableBranch.getValueAt(baris, 4);
            TxtLongitude.setText(v4 == null ? null : v4.toString());
            Object v5 = TableBranch.getValueAt(baris, 5);
            TxtIdStore.setText(v5 == null ? null : v5.toString());
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }//GEN-LAST:event_TableBranchMouseClicked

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
        java.awt.EventQueue.invokeLater(() -> new framebranch().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnHapus;
    private javax.swing.JLabel LblAddress;
    private javax.swing.JLabel LblIdBranch;
    private javax.swing.JLabel LblIdStore;
    private javax.swing.JLabel LblLatitude;
    private javax.swing.JLabel LblLongitude;
    private javax.swing.JLabel LblName;
    private javax.swing.JLabel jLabelJudul;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable TableBranch;
    private javax.swing.JTextField TxtAddress;
    private javax.swing.JTextField TxtIdBranch;
    private javax.swing.JTextField TxtIdStore;
    private javax.swing.JTextField TxtLatitude;
    private javax.swing.JTextField TxtLongitude;
    private javax.swing.JTextField TxtName;
    private javax.swing.JToggleButton BtnSimpan;
    private javax.swing.JToggleButton BtnUbah;
    // End of variables declaration//GEN-END:variables
}
