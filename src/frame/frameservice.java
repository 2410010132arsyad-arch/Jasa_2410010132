package frame;

import crud.crud;
import javax.swing.JOptionPane;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class frameservice extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frameservice.class.getName());
    private crud Perintah;

    public frameservice() {
        initComponents();
        this.setLocationRelativeTo(null);
        Perintah = new crud();
        tampilDataService();
    }

    private void tampilDataService() {
        try {
            DefaultTableModel modelService = new DefaultTableModel();
            modelService.addColumn("Id Service");
            modelService.addColumn("Nama Service");
            modelService.addColumn("Harga Minimum");
            modelService.addColumn("Id Store");

            Statement tampilData = Perintah.koneksidb.createStatement();
            ResultSet barisData = tampilData.executeQuery("SELECT * FROM `service`");
            while (barisData.next()) {
                Object[] isiBaris = {
                    barisData.getString("id_service"),
                    barisData.getString("name"),
                    barisData.getString("minimum_price"),
                    barisData.getString("id_store"),
                };
                modelService.addRow(isiBaris);
            }

            TableService.setModel(modelService);
        } catch (Exception e) {
        }
    }

    private void bersihkanForm() {
        TxtIdService.setText(null);
        TxtName.setText(null);
        TxtMinimumPrice.setText(null);
        TxtIdStore.setText(null);
        TxtIdService.requestFocus();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabelJudul = new javax.swing.JLabel();
        LblIdService = new javax.swing.JLabel();
        TxtIdService = new javax.swing.JTextField();
        LblName = new javax.swing.JLabel();
        TxtName = new javax.swing.JTextField();
        LblMinimumPrice = new javax.swing.JLabel();
        TxtMinimumPrice = new javax.swing.JTextField();
        LblIdStore = new javax.swing.JLabel();
        TxtIdStore = new javax.swing.JTextField();
        BtnSimpan = new javax.swing.JToggleButton();
        BtnUbah = new javax.swing.JToggleButton();
        BtnHapus = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        TableService = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Frame Service");

        jLabelJudul.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabelJudul.setText("Frame Service");

        LblIdService.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblIdService.setText("Id Service");

        TxtIdService.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        TxtIdService.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                TxtIdServiceKeyReleased(evt);
            }
        });

        LblName.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblName.setText("Nama Service");

        TxtName.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblMinimumPrice.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblMinimumPrice.setText("Harga Minimum");

        TxtMinimumPrice.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblIdStore.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblIdStore.setText("Id Store");

        TxtIdStore.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        BtnSimpan.setText("SIMPAN");
        BtnSimpan.addActionListener(this::BtnSimpanActionPerformed);

        BtnUbah.setText("UBAH");
        BtnUbah.addActionListener(this::BtnUbahActionPerformed);

        BtnHapus.setText("HAPUS");
        BtnHapus.addActionListener(this::BtnHapusActionPerformed);

        TableService.setModel(new javax.swing.table.DefaultTableModel(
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
        TableService.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        TableService.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TableServiceMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(TableService);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(30, 30, 30)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(LblIdService)
                        .addComponent(LblName)
                        .addComponent(LblMinimumPrice)
                        .addComponent(LblIdStore))
                    .addGap(20, 20, 20)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(TxtIdService, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtName, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtMinimumPrice, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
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
                        .addComponent(LblIdService, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtIdService, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblName, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblMinimumPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtMinimumPrice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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
            if (TxtIdService.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Id Service Belum Diisi");
                TxtIdService.requestFocus();
            }else if (TxtName.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Nama Service Belum Diisi");
                TxtName.requestFocus();
            }else if (TxtMinimumPrice.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Harga Minimum Belum Diisi");
                TxtMinimumPrice.requestFocus();
            }else if (TxtIdStore.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Id Store Belum Diisi");
                TxtIdStore.requestFocus();
            }else{
                int idService = Integer.parseInt(TxtIdService.getText().trim());
                String name = TxtName.getText().trim();
                String minimumPrice = TxtMinimumPrice.getText().trim();
                int idStore = Integer.parseInt(TxtIdStore.getText().trim());
                Perintah.simpanService(idService, name, minimumPrice, idStore);
                if (Perintah.DUBLIKASIDATA==true){
                    TxtName.setText(Perintah.VAR_SERVICE_NAME);
                    TxtMinimumPrice.setText(Perintah.VAR_SERVICE_MINIMUM_PRICE);
                    TxtIdStore.setText(Perintah.VAR_SERVICE_ID_STORE);
                }
                tampilDataService();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnUbahActionPerformed
        // TODO add your handling code here:
        try {
            if (TxtIdService.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Silahkan Pilih Data Terlebih Dahulu");
                TxtIdService.requestFocus();
            } else {
                int idService = Integer.parseInt(TxtIdService.getText().trim());
                String name = TxtName.getText().trim();
                String minimumPrice = TxtMinimumPrice.getText().trim();
                int idStore = Integer.parseInt(TxtIdStore.getText().trim());
                Perintah.ubahService(idService, name, minimumPrice, idStore);
                tampilDataService();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_BtnUbahActionPerformed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        // TODO add your handling code here:
        try {
            if (TxtIdService.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Silahkan Pilih Data Terlebih Dahulu");
                TxtIdService.requestFocus();
            } else {
                int id = Integer.parseInt(TxtIdService.getText().trim());
                Perintah.hapusService(id);
                bersihkanForm();
                tampilDataService();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_BtnHapusActionPerformed

    private void TxtIdServiceKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxtIdServiceKeyReleased
        // TODO add your handling code here:
        try {
            String cari = "SELECT * FROM `service` WHERE id_service=?";
            PreparedStatement cek = Perintah.koneksidb.prepareStatement(cari);
            cek.setString(1, TxtIdService.getText().trim());
            ResultSet data = cek.executeQuery();
            if (data.next()) {
                TxtName.setText(data.getString("name"));
                TxtMinimumPrice.setText(data.getString("minimum_price"));
                TxtIdStore.setText(data.getString("id_store"));
            }
        } catch (Exception e) {
        }
    }//GEN-LAST:event_TxtIdServiceKeyReleased

    private void TableServiceMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TableServiceMouseClicked
        // TODO add your handling code here:
        try {
            int baris = TableService.getSelectedRow();

            Object v0 = TableService.getValueAt(baris, 0);
            TxtIdService.setText(v0 == null ? null : v0.toString());
            Object v1 = TableService.getValueAt(baris, 1);
            TxtName.setText(v1 == null ? null : v1.toString());
            Object v2 = TableService.getValueAt(baris, 2);
            TxtMinimumPrice.setText(v2 == null ? null : v2.toString());
            Object v3 = TableService.getValueAt(baris, 3);
            TxtIdStore.setText(v3 == null ? null : v3.toString());
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }//GEN-LAST:event_TableServiceMouseClicked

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
        java.awt.EventQueue.invokeLater(() -> new frameservice().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnHapus;
    private javax.swing.JLabel LblIdService;
    private javax.swing.JLabel LblIdStore;
    private javax.swing.JLabel LblMinimumPrice;
    private javax.swing.JLabel LblName;
    private javax.swing.JLabel jLabelJudul;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable TableService;
    private javax.swing.JTextField TxtIdService;
    private javax.swing.JTextField TxtIdStore;
    private javax.swing.JTextField TxtMinimumPrice;
    private javax.swing.JTextField TxtName;
    private javax.swing.JToggleButton BtnSimpan;
    private javax.swing.JToggleButton BtnUbah;
    // End of variables declaration//GEN-END:variables
}
