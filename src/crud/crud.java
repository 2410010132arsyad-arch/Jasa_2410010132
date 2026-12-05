package crud;

import java.sql.*;
import javax.swing.JOptionPane;

public class crud {
    private String username = "root";
    private String password = "";
    private String urlDatabase = "jdbc:mysql://localhost:3306/jasa_2410010132";
    public Connection koneksidb;
    public boolean DUBLIKASIDATA = false;

    public String VAR_STORE_NAME,VAR_STORE_ADDRESS,VAR_STORE_LATITUDE,VAR_STORE_LONGITUDE,VAR_STORE_FILE_NAME,VAR_STORE_MIME,VAR_STORE_ORIGINAL_FILENAME = null;
    public String VAR_BRANCH_NAME,VAR_BRANCH_ADDRESS,VAR_BRANCH_LATITUDE,VAR_BRANCH_LONGITUDE,VAR_BRANCH_ID_STORE = null;
    public String VAR_SERVICE_NAME,VAR_SERVICE_MINIMUM_PRICE,VAR_SERVICE_ID_STORE = null;
    public String VAR_PROMO_NAME,VAR_PROMO_START_DATE,VAR_PROMO_END_DATE,VAR_PROMO_PROMO_DETAILS,VAR_PROMO_ID_STORE = null;
    public String VAR_USER_NAME,VAR_USER_EMAIL,VAR_USER_PASSWORD,VAR_USER_ROLE = null;
    public String VAR_TRANSACTION_ID_USER,VAR_TRANSACTION_ID_STORE,VAR_TRANSACTION_ID_SERVICE,VAR_TRANSACTION_NAME,VAR_TRANSACTION_PHONE,VAR_TRANSACTION_FILE_NAME,VAR_TRANSACTION_FILE_PATH,VAR_TRANSACTION_FILE_SIZE,VAR_TRANSACTION_MESSAGE,VAR_TRANSACTION_DELIVERY_TYPE,VAR_TRANSACTION_DELIVERY_ADDRESS,VAR_TRANSACTION_TRANS_DATE,VAR_TRANSACTION_PRICE,VAR_TRANSACTION_STATUS = null;

    public crud() {
        try {
            Driver driverku = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(urlDatabase, username, password);
            System.out.print("database terkoneksi");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void simpanStore(int id_store,
            String name,
            String address,
            String latitude,
            String longitude,
            String file_name,
            String mime,
            String original_filename) {
        try {
            String sqlSimpan = "insert into `store` (id_store, name, address, latitude, longitude, file_name, mime, original_filename) "
                    + "value(?,?,?,?,?,?,?,?)";
            String duplikasi = "SELECT * FROM `store` WHERE id_store=?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, id_store);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                this.VAR_STORE_NAME = data.getString("name");
                this.VAR_STORE_ADDRESS = data.getString("address");
                this.VAR_STORE_LATITUDE = data.getString("latitude");
                this.VAR_STORE_LONGITUDE = data.getString("longitude");
                this.VAR_STORE_FILE_NAME = data.getString("file_name");
                this.VAR_STORE_MIME = data.getString("mime");
                this.VAR_STORE_ORIGINAL_FILENAME = data.getString("original_filename");
                this.DUBLIKASIDATA = true;
                JOptionPane.showMessageDialog(null, "data yang dimasukan sudah ada");
            } else {
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, id_store);
                perintah.setString(2, name);
                perintah.setString(3, address);
                perintah.setString(4, latitude);
                perintah.setString(5, longitude);
                perintah.setString(6, file_name);
                perintah.setString(7, mime);
                perintah.setString(8, original_filename);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
                this.DUBLIKASIDATA = false;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahStore(int id_store,
            String name,
            String address,
            String latitude,
            String longitude,
            String file_name,
            String mime,
            String original_filename) {
        try {
            String sqlUbah = "UPDATE `store` SET name=?, address=?, latitude=?, longitude=?, file_name=?, mime=?, original_filename=? WHERE id_store=?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setInt(8, id_store);
            perintah.setString(1, name);
            perintah.setString(2, address);
            perintah.setString(3, latitude);
            perintah.setString(4, longitude);
            perintah.setString(5, file_name);
            perintah.setString(6, mime);
            perintah.setString(7, original_filename);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusStore(int id) {
        try {
            String sqlHapus = "delete from `store` where id_store = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil hapus");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void simpanBranch(int id_branch,
            String name,
            String address,
            String latitude,
            String longitude,
            int id_store) {
        try {
            String sqlSimpan = "insert into `branch` (id_branch, name, address, latitude, longitude, id_store) "
                    + "value(?,?,?,?,?,?)";
            String duplikasi = "SELECT * FROM `branch` WHERE id_branch=?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, id_branch);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                this.VAR_BRANCH_NAME = data.getString("name");
                this.VAR_BRANCH_ADDRESS = data.getString("address");
                this.VAR_BRANCH_LATITUDE = data.getString("latitude");
                this.VAR_BRANCH_LONGITUDE = data.getString("longitude");
                this.VAR_BRANCH_ID_STORE = data.getString("id_store");
                this.DUBLIKASIDATA = true;
                JOptionPane.showMessageDialog(null, "data yang dimasukan sudah ada");
            } else {
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, id_branch);
                perintah.setString(2, name);
                perintah.setString(3, address);
                perintah.setString(4, latitude);
                perintah.setString(5, longitude);
                perintah.setInt(6, id_store);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
                this.DUBLIKASIDATA = false;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahBranch(int id_branch,
            String name,
            String address,
            String latitude,
            String longitude,
            int id_store) {
        try {
            String sqlUbah = "UPDATE `branch` SET name=?, address=?, latitude=?, longitude=?, id_store=? WHERE id_branch=?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setInt(6, id_branch);
            perintah.setString(1, name);
            perintah.setString(2, address);
            perintah.setString(3, latitude);
            perintah.setString(4, longitude);
            perintah.setInt(5, id_store);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusBranch(int id) {
        try {
            String sqlHapus = "delete from `branch` where id_branch = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil hapus");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void simpanService(int id_service,
            String name,
            String minimum_price,
            int id_store) {
        try {
            String sqlSimpan = "insert into `service` (id_service, name, minimum_price, id_store) "
                    + "value(?,?,?,?)";
            String duplikasi = "SELECT * FROM `service` WHERE id_service=?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, id_service);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                this.VAR_SERVICE_NAME = data.getString("name");
                this.VAR_SERVICE_MINIMUM_PRICE = data.getString("minimum_price");
                this.VAR_SERVICE_ID_STORE = data.getString("id_store");
                this.DUBLIKASIDATA = true;
                JOptionPane.showMessageDialog(null, "data yang dimasukan sudah ada");
            } else {
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, id_service);
                perintah.setString(2, name);
                perintah.setString(3, minimum_price);
                perintah.setInt(4, id_store);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
                this.DUBLIKASIDATA = false;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahService(int id_service,
            String name,
            String minimum_price,
            int id_store) {
        try {
            String sqlUbah = "UPDATE `service` SET name=?, minimum_price=?, id_store=? WHERE id_service=?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setInt(4, id_service);
            perintah.setString(1, name);
            perintah.setString(2, minimum_price);
            perintah.setInt(3, id_store);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusService(int id) {
        try {
            String sqlHapus = "delete from `service` where id_service = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil hapus");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void simpanPromo(int id_promo,
            String name,
            String start_date,
            String end_date,
            String promo_details,
            int id_store) {
        try {
            String sqlSimpan = "insert into `promo` (id_promo, name, start_date, end_date, promo_details, id_store) "
                    + "value(?,?,?,?,?,?)";
            String duplikasi = "SELECT * FROM `promo` WHERE id_promo=?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, id_promo);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                this.VAR_PROMO_NAME = data.getString("name");
                this.VAR_PROMO_START_DATE = data.getString("start_date");
                this.VAR_PROMO_END_DATE = data.getString("end_date");
                this.VAR_PROMO_PROMO_DETAILS = data.getString("promo_details");
                this.VAR_PROMO_ID_STORE = data.getString("id_store");
                this.DUBLIKASIDATA = true;
                JOptionPane.showMessageDialog(null, "data yang dimasukan sudah ada");
            } else {
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, id_promo);
                perintah.setString(2, name);
                perintah.setString(3, start_date);
                perintah.setString(4, end_date);
                perintah.setString(5, promo_details);
                perintah.setInt(6, id_store);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
                this.DUBLIKASIDATA = false;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahPromo(int id_promo,
            String name,
            String start_date,
            String end_date,
            String promo_details,
            int id_store) {
        try {
            String sqlUbah = "UPDATE `promo` SET name=?, start_date=?, end_date=?, promo_details=?, id_store=? WHERE id_promo=?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setInt(6, id_promo);
            perintah.setString(1, name);
            perintah.setString(2, start_date);
            perintah.setString(3, end_date);
            perintah.setString(4, promo_details);
            perintah.setInt(5, id_store);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusPromo(int id) {
        try {
            String sqlHapus = "delete from `promo` where id_promo = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil hapus");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void simpanUser(int id_user,
            String name,
            String email,
            String password,
            String role) {
        try {
            String sqlSimpan = "insert into `user` (id_user, name, email, password, role) "
                    + "value(?,?,?,?,?)";
            String duplikasi = "SELECT * FROM `user` WHERE id_user=?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, id_user);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                this.VAR_USER_NAME = data.getString("name");
                this.VAR_USER_EMAIL = data.getString("email");
                this.VAR_USER_PASSWORD = data.getString("password");
                this.VAR_USER_ROLE = data.getString("role");
                this.DUBLIKASIDATA = true;
                JOptionPane.showMessageDialog(null, "data yang dimasukan sudah ada");
            } else {
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, id_user);
                perintah.setString(2, name);
                perintah.setString(3, email);
                perintah.setString(4, password);
                perintah.setString(5, role);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
                this.DUBLIKASIDATA = false;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahUser(int id_user,
            String name,
            String email,
            String password,
            String role) {
        try {
            String sqlUbah = "UPDATE `user` SET name=?, email=?, password=?, role=? WHERE id_user=?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setInt(5, id_user);
            perintah.setString(1, name);
            perintah.setString(2, email);
            perintah.setString(3, password);
            perintah.setString(4, role);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusUser(int id) {
        try {
            String sqlHapus = "delete from `user` where id_user = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil hapus");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void simpanTransaction(int id_trans,
            int id_user,
            int id_store,
            int id_service,
            String name,
            String phone,
            String file_name,
            String file_path,
            String file_size,
            String message,
            String delivery_type,
            String delivery_address,
            String trans_date,
            String price,
            String status) {
        try {
            String sqlSimpan = "insert into `transaction` (id_trans, id_user, id_store, id_service, name, phone, file_name, file_path, file_size, message, delivery_type, delivery_address, trans_date, price, status) "
                    + "value(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            String duplikasi = "SELECT * FROM `transaction` WHERE id_trans=?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, id_trans);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                this.VAR_TRANSACTION_ID_USER = data.getString("id_user");
                this.VAR_TRANSACTION_ID_STORE = data.getString("id_store");
                this.VAR_TRANSACTION_ID_SERVICE = data.getString("id_service");
                this.VAR_TRANSACTION_NAME = data.getString("name");
                this.VAR_TRANSACTION_PHONE = data.getString("phone");
                this.VAR_TRANSACTION_FILE_NAME = data.getString("file_name");
                this.VAR_TRANSACTION_FILE_PATH = data.getString("file_path");
                this.VAR_TRANSACTION_FILE_SIZE = data.getString("file_size");
                this.VAR_TRANSACTION_MESSAGE = data.getString("message");
                this.VAR_TRANSACTION_DELIVERY_TYPE = data.getString("delivery_type");
                this.VAR_TRANSACTION_DELIVERY_ADDRESS = data.getString("delivery_address");
                this.VAR_TRANSACTION_TRANS_DATE = data.getString("trans_date");
                this.VAR_TRANSACTION_PRICE = data.getString("price");
                this.VAR_TRANSACTION_STATUS = data.getString("status");
                this.DUBLIKASIDATA = true;
                JOptionPane.showMessageDialog(null, "data yang dimasukan sudah ada");
            } else {
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, id_trans);
                perintah.setInt(2, id_user);
                perintah.setInt(3, id_store);
                perintah.setInt(4, id_service);
                perintah.setString(5, name);
                perintah.setString(6, phone);
                perintah.setString(7, file_name);
                perintah.setString(8, file_path);
                perintah.setString(9, file_size);
                perintah.setString(10, message);
                perintah.setString(11, delivery_type);
                perintah.setString(12, delivery_address);
                perintah.setString(13, trans_date);
                perintah.setString(14, price);
                perintah.setString(15, status);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
                this.DUBLIKASIDATA = false;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahTransaction(int id_trans,
            int id_user,
            int id_store,
            int id_service,
            String name,
            String phone,
            String file_name,
            String file_path,
            String file_size,
            String message,
            String delivery_type,
            String delivery_address,
            String trans_date,
            String price,
            String status) {
        try {
            String sqlUbah = "UPDATE `transaction` SET id_user=?, id_store=?, id_service=?, name=?, phone=?, file_name=?, file_path=?, file_size=?, message=?, delivery_type=?, delivery_address=?, trans_date=?, price=?, status=? WHERE id_trans=?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setInt(15, id_trans);
            perintah.setInt(1, id_user);
            perintah.setInt(2, id_store);
            perintah.setInt(3, id_service);
            perintah.setString(4, name);
            perintah.setString(5, phone);
            perintah.setString(6, file_name);
            perintah.setString(7, file_path);
            perintah.setString(8, file_size);
            perintah.setString(9, message);
            perintah.setString(10, delivery_type);
            perintah.setString(11, delivery_address);
            perintah.setString(12, trans_date);
            perintah.setString(13, price);
            perintah.setString(14, status);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusTransaction(int id) {
        try {
            String sqlHapus = "delete from `transaction` where id_trans = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil hapus");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

}
