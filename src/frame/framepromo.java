package frame;

import crud.crud;
import javax.swing.JOptionPane;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class framepromo extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(framepromo.class.getName());
    private crud Perintah;

    public framepromo() {
        initComponents();
        this.setLocationRelativeTo(null);
        Perintah = new crud();
        tampilDataPromo();
    }

    private void tampilDataPromo() {
        try {
            DefaultTableModel modelPromo = new DefaultTableModel();
            modelPromo.addColumn("Id Promo");
            modelPromo.addColumn("Nama Promo");
            modelPromo.addColumn("Start Date (yyyy-MM-dd)");
            modelPromo.addColumn("End Date (yyyy-MM-dd)");
            modelPromo.addColumn("Promo Details");
            modelPromo.addColumn("Id Store");

            Statement tampilData = Perintah.koneksidb.createStatement();
            ResultSet barisData = tampilData.executeQuery("SELECT * FROM `promo`");
            while (barisData.next()) {
                Object[] isiBaris = {
                    barisData.getString("id_promo"),
                    barisData.getString("name"),
                    barisData.getString("start_date"),
                    barisData.getString("end_date"),
                    barisData.getString("promo_details"),
                    barisData.getString("id_store"),
                };
                modelPromo.addRow(isiBaris);
            }

            TablePromo.setModel(modelPromo);
        } catch (Exception e) {
        }
    }

    private void bersihkanForm() {
        TxtIdPromo.setText(null);
        TxtName.setText(null);
        TxtStartDate.setText(null);
        TxtEndDate.setText(null);
        TxtPromoDetails.setText(null);
        TxtIdStore.setText(null);
        TxtIdPromo.requestFocus();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabelJudul = new javax.swing.JLabel();
        LblIdPromo = new javax.swing.JLabel();
        TxtIdPromo = new javax.swing.JTextField();
        LblName = new javax.swing.JLabel();
        TxtName = new javax.swing.JTextField();
        LblStartDate = new javax.swing.JLabel();
        TxtStartDate = new javax.swing.JTextField();
        LblEndDate = new javax.swing.JLabel();
        TxtEndDate = new javax.swing.JTextField();
        LblPromoDetails = new javax.swing.JLabel();
        TxtPromoDetails = new javax.swing.JTextField();
        LblIdStore = new javax.swing.JLabel();
        TxtIdStore = new javax.swing.JTextField();
        BtnSimpan = new javax.swing.JToggleButton();
        BtnUbah = new javax.swing.JToggleButton();
        BtnHapus = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        TablePromo = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Frame Promo");

        jLabelJudul.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabelJudul.setText("Frame Promo");

        LblIdPromo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblIdPromo.setText("Id Promo");

        TxtIdPromo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        TxtIdPromo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                TxtIdPromoKeyReleased(evt);
            }
        });

        LblName.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblName.setText("Nama Promo");

        TxtName.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblStartDate.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblStartDate.setText("Start Date (yyyy-MM-dd)");

        TxtStartDate.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblEndDate.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblEndDate.setText("End Date (yyyy-MM-dd)");

        TxtEndDate.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblPromoDetails.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblPromoDetails.setText("Promo Details");

        TxtPromoDetails.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblIdStore.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblIdStore.setText("Id Store");

        TxtIdStore.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        BtnSimpan.setText("SIMPAN");
        BtnSimpan.addActionListener(this::BtnSimpanActionPerformed);

        BtnUbah.setText("UBAH");
        BtnUbah.addActionListener(this::BtnUbahActionPerformed);

        BtnHapus.setText("HAPUS");
        BtnHapus.addActionListener(this::BtnHapusActionPerformed);

        TablePromo.setModel(new javax.swing.table.DefaultTableModel(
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
        TablePromo.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        TablePromo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TablePromoMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(TablePromo);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(30, 30, 30)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(LblIdPromo)
                        .addComponent(LblName)
                        .addComponent(LblStartDate)
                        .addComponent(LblEndDate)
                        .addComponent(LblPromoDetails)
                        .addComponent(LblIdStore))
                    .addGap(20, 20, 20)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(TxtIdPromo, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtName, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtStartDate, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtEndDate, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtPromoDetails, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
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
                        .addComponent(LblIdPromo, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtIdPromo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblName, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblStartDate, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtStartDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblEndDate, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtEndDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblPromoDetails, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtPromoDetails, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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
            if (TxtIdPromo.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Id Promo Belum Diisi");
                TxtIdPromo.requestFocus();
            }else if (TxtName.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Nama Promo Belum Diisi");
                TxtName.requestFocus();
            }else if (TxtStartDate.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Start Date Belum Diisi");
                TxtStartDate.requestFocus();
            }else if (TxtEndDate.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "End Date Belum Diisi");
                TxtEndDate.requestFocus();
            }else if (TxtIdStore.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Id Store Belum Diisi");
                TxtIdStore.requestFocus();
            }else{
                int idPromo = Integer.parseInt(TxtIdPromo.getText().trim());
                String name = TxtName.getText().trim();
                String startDate = TxtStartDate.getText().trim();
                String endDate = TxtEndDate.getText().trim();
                String promoDetails = TxtPromoDetails.getText().trim();
                int idStore = Integer.parseInt(TxtIdStore.getText().trim());
                Perintah.simpanPromo(idPromo, name, startDate, endDate, promoDetails, idStore);
                if (Perintah.DUBLIKASIDATA==true){
                    TxtName.setText(Perintah.VAR_PROMO_NAME);
                    TxtStartDate.setText(Perintah.VAR_PROMO_START_DATE);
                    TxtEndDate.setText(Perintah.VAR_PROMO_END_DATE);
                    TxtPromoDetails.setText(Perintah.VAR_PROMO_PROMO_DETAILS);
                    TxtIdStore.setText(Perintah.VAR_PROMO_ID_STORE);
                }
                tampilDataPromo();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnUbahActionPerformed
        // TODO add your handling code here:
        try {
            if (TxtIdPromo.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Silahkan Pilih Data Terlebih Dahulu");
                TxtIdPromo.requestFocus();
            } else {
                int idPromo = Integer.parseInt(TxtIdPromo.getText().trim());
                String name = TxtName.getText().trim();
                String startDate = TxtStartDate.getText().trim();
                String endDate = TxtEndDate.getText().trim();
                String promoDetails = TxtPromoDetails.getText().trim();
                int idStore = Integer.parseInt(TxtIdStore.getText().trim());
                Perintah.ubahPromo(idPromo, name, startDate, endDate, promoDetails, idStore);
                tampilDataPromo();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_BtnUbahActionPerformed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        // TODO add your handling code here:
        try {
            if (TxtIdPromo.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Silahkan Pilih Data Terlebih Dahulu");
                TxtIdPromo.requestFocus();
            } else {
                int id = Integer.parseInt(TxtIdPromo.getText().trim());
                Perintah.hapusPromo(id);
                bersihkanForm();
                tampilDataPromo();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_BtnHapusActionPerformed

    private void TxtIdPromoKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxtIdPromoKeyReleased
        // TODO add your handling code here:
        try {
            String cari = "SELECT * FROM `promo` WHERE id_promo=?";
            PreparedStatement cek = Perintah.koneksidb.prepareStatement(cari);
            cek.setString(1, TxtIdPromo.getText().trim());
            ResultSet data = cek.executeQuery();
            if (data.next()) {
                TxtName.setText(data.getString("name"));
                TxtStartDate.setText(data.getString("start_date"));
                TxtEndDate.setText(data.getString("end_date"));
                TxtPromoDetails.setText(data.getString("promo_details"));
                TxtIdStore.setText(data.getString("id_store"));
            }
        } catch (Exception e) {
        }
    }//GEN-LAST:event_TxtIdPromoKeyReleased

    private void TablePromoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TablePromoMouseClicked
        // TODO add your handling code here:
        try {
            int baris = TablePromo.getSelectedRow();

            Object v0 = TablePromo.getValueAt(baris, 0);
            TxtIdPromo.setText(v0 == null ? null : v0.toString());
            Object v1 = TablePromo.getValueAt(baris, 1);
            TxtName.setText(v1 == null ? null : v1.toString());
            Object v2 = TablePromo.getValueAt(baris, 2);
            TxtStartDate.setText(v2 == null ? null : v2.toString());
            Object v3 = TablePromo.getValueAt(baris, 3);
            TxtEndDate.setText(v3 == null ? null : v3.toString());
            Object v4 = TablePromo.getValueAt(baris, 4);
            TxtPromoDetails.setText(v4 == null ? null : v4.toString());
            Object v5 = TablePromo.getValueAt(baris, 5);
            TxtIdStore.setText(v5 == null ? null : v5.toString());
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }//GEN-LAST:event_TablePromoMouseClicked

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
        java.awt.EventQueue.invokeLater(() -> new framepromo().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnHapus;
    private javax.swing.JLabel LblEndDate;
    private javax.swing.JLabel LblIdPromo;
    private javax.swing.JLabel LblIdStore;
    private javax.swing.JLabel LblName;
    private javax.swing.JLabel LblPromoDetails;
    private javax.swing.JLabel LblStartDate;
    private javax.swing.JLabel jLabelJudul;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable TablePromo;
    private javax.swing.JTextField TxtEndDate;
    private javax.swing.JTextField TxtIdPromo;
    private javax.swing.JTextField TxtIdStore;
    private javax.swing.JTextField TxtName;
    private javax.swing.JTextField TxtPromoDetails;
    private javax.swing.JTextField TxtStartDate;
    private javax.swing.JToggleButton BtnSimpan;
    private javax.swing.JToggleButton BtnUbah;
    // End of variables declaration//GEN-END:variables
}
