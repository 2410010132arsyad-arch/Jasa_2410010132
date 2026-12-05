package frame;

import crud.crud;
import javax.swing.JOptionPane;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class frametransaction extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frametransaction.class.getName());
    private crud Perintah;

    public frametransaction() {
        initComponents();
        this.setLocationRelativeTo(null);
        Perintah = new crud();
        tampilDataTransaction();
    }

    private void tampilDataTransaction() {
        try {
            DefaultTableModel modelTransaction = new DefaultTableModel();
            modelTransaction.addColumn("Id Trans");
            modelTransaction.addColumn("Id User");
            modelTransaction.addColumn("Id Store");
            modelTransaction.addColumn("Id Service");
            modelTransaction.addColumn("Nama");
            modelTransaction.addColumn("Phone");
            modelTransaction.addColumn("File Name");
            modelTransaction.addColumn("File Path");
            modelTransaction.addColumn("File Size");
            modelTransaction.addColumn("Message");
            modelTransaction.addColumn("Delivery Type");
            modelTransaction.addColumn("Delivery Address");
            modelTransaction.addColumn("Trans Date (yyyy-MM-dd HH:mm:ss)");
            modelTransaction.addColumn("Price");
            modelTransaction.addColumn("Status");

            Statement tampilData = Perintah.koneksidb.createStatement();
            ResultSet barisData = tampilData.executeQuery("SELECT * FROM `transaction`");
            while (barisData.next()) {
                Object[] isiBaris = {
                    barisData.getString("id_trans"),
                    barisData.getString("id_user"),
                    barisData.getString("id_store"),
                    barisData.getString("id_service"),
                    barisData.getString("name"),
                    barisData.getString("phone"),
                    barisData.getString("file_name"),
                    barisData.getString("file_path"),
                    barisData.getString("file_size"),
                    barisData.getString("message"),
                    barisData.getString("delivery_type"),
                    barisData.getString("delivery_address"),
                    barisData.getString("trans_date"),
                    barisData.getString("price"),
                    barisData.getString("status"),
                };
                modelTransaction.addRow(isiBaris);
            }

            TableTransaction.setModel(modelTransaction);
        } catch (Exception e) {
        }
    }

    private void bersihkanForm() {
        TxtIdTrans.setText(null);
        TxtIdUser.setText(null);
        TxtIdStore.setText(null);
        TxtIdService.setText(null);
        TxtName.setText(null);
        TxtPhone.setText(null);
        TxtFileName.setText(null);
        TxtFilePath.setText(null);
        TxtFileSize.setText(null);
        TxtMessage.setText(null);
        TxtDeliveryType.setText(null);
        TxtDeliveryAddress.setText(null);
        TxtTransDate.setText(null);
        TxtPrice.setText(null);
        TxtStatus.setText(null);
        TxtIdTrans.requestFocus();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabelJudul = new javax.swing.JLabel();
        LblIdTrans = new javax.swing.JLabel();
        TxtIdTrans = new javax.swing.JTextField();
        LblIdUser = new javax.swing.JLabel();
        TxtIdUser = new javax.swing.JTextField();
        LblIdStore = new javax.swing.JLabel();
        TxtIdStore = new javax.swing.JTextField();
        LblIdService = new javax.swing.JLabel();
        TxtIdService = new javax.swing.JTextField();
        LblName = new javax.swing.JLabel();
        TxtName = new javax.swing.JTextField();
        LblPhone = new javax.swing.JLabel();
        TxtPhone = new javax.swing.JTextField();
        LblFileName = new javax.swing.JLabel();
        TxtFileName = new javax.swing.JTextField();
        LblFilePath = new javax.swing.JLabel();
        TxtFilePath = new javax.swing.JTextField();
        LblFileSize = new javax.swing.JLabel();
        TxtFileSize = new javax.swing.JTextField();
        LblMessage = new javax.swing.JLabel();
        TxtMessage = new javax.swing.JTextField();
        LblDeliveryType = new javax.swing.JLabel();
        TxtDeliveryType = new javax.swing.JTextField();
        LblDeliveryAddress = new javax.swing.JLabel();
        TxtDeliveryAddress = new javax.swing.JTextField();
        LblTransDate = new javax.swing.JLabel();
        TxtTransDate = new javax.swing.JTextField();
        LblPrice = new javax.swing.JLabel();
        TxtPrice = new javax.swing.JTextField();
        LblStatus = new javax.swing.JLabel();
        TxtStatus = new javax.swing.JTextField();
        BtnSimpan = new javax.swing.JToggleButton();
        BtnUbah = new javax.swing.JToggleButton();
        BtnHapus = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        TableTransaction = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Frame Transaction");

        jLabelJudul.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabelJudul.setText("Frame Transaction");

        LblIdTrans.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblIdTrans.setText("Id Trans");

        TxtIdTrans.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        TxtIdTrans.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                TxtIdTransKeyReleased(evt);
            }
        });

        LblIdUser.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblIdUser.setText("Id User");

        TxtIdUser.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblIdStore.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblIdStore.setText("Id Store");

        TxtIdStore.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblIdService.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblIdService.setText("Id Service");

        TxtIdService.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblName.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblName.setText("Nama");

        TxtName.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblPhone.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblPhone.setText("Phone");

        TxtPhone.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblFileName.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblFileName.setText("File Name");

        TxtFileName.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblFilePath.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblFilePath.setText("File Path");

        TxtFilePath.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblFileSize.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblFileSize.setText("File Size");

        TxtFileSize.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblMessage.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblMessage.setText("Message");

        TxtMessage.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblDeliveryType.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblDeliveryType.setText("Delivery Type");

        TxtDeliveryType.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblDeliveryAddress.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblDeliveryAddress.setText("Delivery Address");

        TxtDeliveryAddress.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblTransDate.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblTransDate.setText("Trans Date (yyyy-MM-dd HH:mm:ss)");

        TxtTransDate.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblPrice.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblPrice.setText("Price");

        TxtPrice.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        LblStatus.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LblStatus.setText("Status");

        TxtStatus.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        BtnSimpan.setText("SIMPAN");
        BtnSimpan.addActionListener(this::BtnSimpanActionPerformed);

        BtnUbah.setText("UBAH");
        BtnUbah.addActionListener(this::BtnUbahActionPerformed);

        BtnHapus.setText("HAPUS");
        BtnHapus.addActionListener(this::BtnHapusActionPerformed);

        TableTransaction.setModel(new javax.swing.table.DefaultTableModel(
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
        TableTransaction.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        TableTransaction.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TableTransactionMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(TableTransaction);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(30, 30, 30)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(LblIdTrans)
                        .addComponent(LblIdUser)
                        .addComponent(LblIdStore)
                        .addComponent(LblIdService)
                        .addComponent(LblName)
                        .addComponent(LblPhone)
                        .addComponent(LblFileName)
                        .addComponent(LblFilePath)
                        .addComponent(LblFileSize)
                        .addComponent(LblMessage)
                        .addComponent(LblDeliveryType)
                        .addComponent(LblDeliveryAddress)
                        .addComponent(LblTransDate)
                        .addComponent(LblPrice)
                        .addComponent(LblStatus))
                    .addGap(20, 20, 20)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(TxtIdTrans, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtIdUser, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtIdStore, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtIdService, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtName, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtPhone, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtFileName, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtFilePath, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtFileSize, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtMessage, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtDeliveryType, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtDeliveryAddress, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtTransDate, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtPrice, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                        .addComponent(TxtStatus, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE))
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
                        .addComponent(LblIdTrans, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtIdTrans, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblIdUser, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtIdUser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblIdStore, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtIdStore, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblIdService, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtIdService, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblName, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtPhone, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblFileName, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtFileName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblFilePath, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtFilePath, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblFileSize, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtFileSize, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblMessage, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtMessage, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblDeliveryType, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtDeliveryType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblDeliveryAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtDeliveryAddress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblTransDate, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtTransDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtPrice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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
            if (TxtIdTrans.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Id Trans Belum Diisi");
                TxtIdTrans.requestFocus();
            }else if (TxtIdUser.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Id User Belum Diisi");
                TxtIdUser.requestFocus();
            }else if (TxtIdStore.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Id Store Belum Diisi");
                TxtIdStore.requestFocus();
            }else if (TxtIdService.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Id Service Belum Diisi");
                TxtIdService.requestFocus();
            }else if (TxtName.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Nama Belum Diisi");
                TxtName.requestFocus();
            }else if (TxtPhone.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Phone Belum Diisi");
                TxtPhone.requestFocus();
            }else if (TxtPrice.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Price Belum Diisi");
                TxtPrice.requestFocus();
            }else if (TxtStatus.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Status Belum Diisi");
                TxtStatus.requestFocus();
            }else{
                int idTrans = Integer.parseInt(TxtIdTrans.getText().trim());
                int idUser = Integer.parseInt(TxtIdUser.getText().trim());
                int idStore = Integer.parseInt(TxtIdStore.getText().trim());
                int idService = Integer.parseInt(TxtIdService.getText().trim());
                String name = TxtName.getText().trim();
                String phone = TxtPhone.getText().trim();
                String fileName = TxtFileName.getText().trim();
                String filePath = TxtFilePath.getText().trim();
                String fileSize = TxtFileSize.getText().trim();
                String message = TxtMessage.getText().trim();
                String deliveryType = TxtDeliveryType.getText().trim();
                String deliveryAddress = TxtDeliveryAddress.getText().trim();
                String transDate = TxtTransDate.getText().trim();
                String price = TxtPrice.getText().trim();
                String status = TxtStatus.getText().trim();
                if (transDate.isEmpty()) {
                    transDate = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date());
                }
                Perintah.simpanTransaction(idTrans, idUser, idStore, idService, name, phone, fileName, filePath, fileSize, message, deliveryType, deliveryAddress, transDate, price, status);
                if (Perintah.DUBLIKASIDATA==true){
                    TxtIdUser.setText(Perintah.VAR_TRANSACTION_ID_USER);
                    TxtIdStore.setText(Perintah.VAR_TRANSACTION_ID_STORE);
                    TxtIdService.setText(Perintah.VAR_TRANSACTION_ID_SERVICE);
                    TxtName.setText(Perintah.VAR_TRANSACTION_NAME);
                    TxtPhone.setText(Perintah.VAR_TRANSACTION_PHONE);
                    TxtFileName.setText(Perintah.VAR_TRANSACTION_FILE_NAME);
                    TxtFilePath.setText(Perintah.VAR_TRANSACTION_FILE_PATH);
                    TxtFileSize.setText(Perintah.VAR_TRANSACTION_FILE_SIZE);
                    TxtMessage.setText(Perintah.VAR_TRANSACTION_MESSAGE);
                    TxtDeliveryType.setText(Perintah.VAR_TRANSACTION_DELIVERY_TYPE);
                    TxtDeliveryAddress.setText(Perintah.VAR_TRANSACTION_DELIVERY_ADDRESS);
                    TxtTransDate.setText(Perintah.VAR_TRANSACTION_TRANS_DATE);
                    TxtPrice.setText(Perintah.VAR_TRANSACTION_PRICE);
                    TxtStatus.setText(Perintah.VAR_TRANSACTION_STATUS);
                }
                tampilDataTransaction();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnUbahActionPerformed
        // TODO add your handling code here:
        try {
            if (TxtIdTrans.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Silahkan Pilih Data Terlebih Dahulu");
                TxtIdTrans.requestFocus();
            } else {
                int idTrans = Integer.parseInt(TxtIdTrans.getText().trim());
                int idUser = Integer.parseInt(TxtIdUser.getText().trim());
                int idStore = Integer.parseInt(TxtIdStore.getText().trim());
                int idService = Integer.parseInt(TxtIdService.getText().trim());
                String name = TxtName.getText().trim();
                String phone = TxtPhone.getText().trim();
                String fileName = TxtFileName.getText().trim();
                String filePath = TxtFilePath.getText().trim();
                String fileSize = TxtFileSize.getText().trim();
                String message = TxtMessage.getText().trim();
                String deliveryType = TxtDeliveryType.getText().trim();
                String deliveryAddress = TxtDeliveryAddress.getText().trim();
                String transDate = TxtTransDate.getText().trim();
                String price = TxtPrice.getText().trim();
                String status = TxtStatus.getText().trim();
                if (transDate.isEmpty()) {
                    transDate = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date());
                }
                Perintah.ubahTransaction(idTrans, idUser, idStore, idService, name, phone, fileName, filePath, fileSize, message, deliveryType, deliveryAddress, transDate, price, status);
                tampilDataTransaction();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_BtnUbahActionPerformed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        // TODO add your handling code here:
        try {
            if (TxtIdTrans.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Silahkan Pilih Data Terlebih Dahulu");
                TxtIdTrans.requestFocus();
            } else {
                int id = Integer.parseInt(TxtIdTrans.getText().trim());
                Perintah.hapusTransaction(id);
                bersihkanForm();
                tampilDataTransaction();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_BtnHapusActionPerformed

    private void TxtIdTransKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxtIdTransKeyReleased
        // TODO add your handling code here:
        try {
            String cari = "SELECT * FROM `transaction` WHERE id_trans=?";
            PreparedStatement cek = Perintah.koneksidb.prepareStatement(cari);
            cek.setString(1, TxtIdTrans.getText().trim());
            ResultSet data = cek.executeQuery();
            if (data.next()) {
                TxtIdUser.setText(data.getString("id_user"));
                TxtIdStore.setText(data.getString("id_store"));
                TxtIdService.setText(data.getString("id_service"));
                TxtName.setText(data.getString("name"));
                TxtPhone.setText(data.getString("phone"));
                TxtFileName.setText(data.getString("file_name"));
                TxtFilePath.setText(data.getString("file_path"));
                TxtFileSize.setText(data.getString("file_size"));
                TxtMessage.setText(data.getString("message"));
                TxtDeliveryType.setText(data.getString("delivery_type"));
                TxtDeliveryAddress.setText(data.getString("delivery_address"));
                TxtTransDate.setText(data.getString("trans_date"));
                TxtPrice.setText(data.getString("price"));
                TxtStatus.setText(data.getString("status"));
            }
        } catch (Exception e) {
        }
    }//GEN-LAST:event_TxtIdTransKeyReleased

    private void TableTransactionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TableTransactionMouseClicked
        // TODO add your handling code here:
        try {
            int baris = TableTransaction.getSelectedRow();

            Object v0 = TableTransaction.getValueAt(baris, 0);
            TxtIdTrans.setText(v0 == null ? null : v0.toString());
            Object v1 = TableTransaction.getValueAt(baris, 1);
            TxtIdUser.setText(v1 == null ? null : v1.toString());
            Object v2 = TableTransaction.getValueAt(baris, 2);
            TxtIdStore.setText(v2 == null ? null : v2.toString());
            Object v3 = TableTransaction.getValueAt(baris, 3);
            TxtIdService.setText(v3 == null ? null : v3.toString());
            Object v4 = TableTransaction.getValueAt(baris, 4);
            TxtName.setText(v4 == null ? null : v4.toString());
            Object v5 = TableTransaction.getValueAt(baris, 5);
            TxtPhone.setText(v5 == null ? null : v5.toString());
            Object v6 = TableTransaction.getValueAt(baris, 6);
            TxtFileName.setText(v6 == null ? null : v6.toString());
            Object v7 = TableTransaction.getValueAt(baris, 7);
            TxtFilePath.setText(v7 == null ? null : v7.toString());
            Object v8 = TableTransaction.getValueAt(baris, 8);
            TxtFileSize.setText(v8 == null ? null : v8.toString());
            Object v9 = TableTransaction.getValueAt(baris, 9);
            TxtMessage.setText(v9 == null ? null : v9.toString());
            Object v10 = TableTransaction.getValueAt(baris, 10);
            TxtDeliveryType.setText(v10 == null ? null : v10.toString());
            Object v11 = TableTransaction.getValueAt(baris, 11);
            TxtDeliveryAddress.setText(v11 == null ? null : v11.toString());
            Object v12 = TableTransaction.getValueAt(baris, 12);
            TxtTransDate.setText(v12 == null ? null : v12.toString());
            Object v13 = TableTransaction.getValueAt(baris, 13);
            TxtPrice.setText(v13 == null ? null : v13.toString());
            Object v14 = TableTransaction.getValueAt(baris, 14);
            TxtStatus.setText(v14 == null ? null : v14.toString());
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }//GEN-LAST:event_TableTransactionMouseClicked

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
        java.awt.EventQueue.invokeLater(() -> new frametransaction().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnHapus;
    private javax.swing.JLabel LblDeliveryAddress;
    private javax.swing.JLabel LblDeliveryType;
    private javax.swing.JLabel LblFileName;
    private javax.swing.JLabel LblFilePath;
    private javax.swing.JLabel LblFileSize;
    private javax.swing.JLabel LblIdService;
    private javax.swing.JLabel LblIdStore;
    private javax.swing.JLabel LblIdTrans;
    private javax.swing.JLabel LblIdUser;
    private javax.swing.JLabel LblMessage;
    private javax.swing.JLabel LblName;
    private javax.swing.JLabel LblPhone;
    private javax.swing.JLabel LblPrice;
    private javax.swing.JLabel LblStatus;
    private javax.swing.JLabel LblTransDate;
    private javax.swing.JLabel jLabelJudul;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable TableTransaction;
    private javax.swing.JTextField TxtDeliveryAddress;
    private javax.swing.JTextField TxtDeliveryType;
    private javax.swing.JTextField TxtFileName;
    private javax.swing.JTextField TxtFilePath;
    private javax.swing.JTextField TxtFileSize;
    private javax.swing.JTextField TxtIdService;
    private javax.swing.JTextField TxtIdStore;
    private javax.swing.JTextField TxtIdTrans;
    private javax.swing.JTextField TxtIdUser;
    private javax.swing.JTextField TxtMessage;
    private javax.swing.JTextField TxtName;
    private javax.swing.JTextField TxtPhone;
    private javax.swing.JTextField TxtPrice;
    private javax.swing.JTextField TxtStatus;
    private javax.swing.JTextField TxtTransDate;
    private javax.swing.JToggleButton BtnSimpan;
    private javax.swing.JToggleButton BtnUbah;
    // End of variables declaration//GEN-END:variables
}
