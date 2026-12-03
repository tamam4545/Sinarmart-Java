package sinarmart.gui;

import sinarmart.model.*;
import sinarmart.service.KasirService;

import javax.swing.*;
import java.awt.Color;
import java.io.File;

/**
 * JFrame Form Pembayaran Transaksi Toko Sinar Mart
 * Updated with Modern Emerald & Clean UI Theme
 */
public class FormPembayaran extends javax.swing.JFrame {

    private final FormTransaksiKasir parentForm;
    private final Transaksi transaksi;
    private final KasirService service = KasirService.getInstance();

    // Palet Warna Senada: Tema Emerald / Modern Teal
    private final Color COLOR_PRIMARY = new Color(0, 128, 105);      // Hijau Emerald / Toska Tua
    private final Color COLOR_TEXT_DARK = new Color(40, 40, 40);     // Hitam Arang untuk Teks
    private final Color COLOR_SECONDARY = new Color(108, 117, 125);  // Abu-abu Tombol Batal
    private final Color COLOR_DANGER = new Color(220, 53, 69);       // Merah Modern

    public FormPembayaran(FormTransaksiKasir parentForm, Transaksi transaksi) {
        this.parentForm = parentForm;
        this.transaksi = transaksi;
        initComponents();
        inisialisasi();
        setLocationRelativeTo(parentForm);
    }

    public FormPembayaran() {
        this(null, null);
    }

    private void inisialisasi() {
        if (transaksi != null) {
            lblTotalTagihan.setText("Rp " + String.format("%,.0f", transaksi.getTotalAkhir()));
            aturTampilanMetode();
        }
    }

    private void aturTampilanMetode() {
        String metode = (String) cbMetode.getSelectedItem();
        if ("Tunai".equalsIgnoreCase(metode)) {
            lblInputUtama.setText("Nominal Uang Diterima (Rp):");
            txtInputUtama.setText("");
            lblInputKedua.setText("Kembalian (Rp):");
            lblInputKedua.setVisible(true);
            txtInputKedua.setVisible(true);
            txtInputKedua.setText("0");
        } else {
            lblInputUtama.setText("Nomor Referensi / Bukti Bayar:");
            txtInputUtama.setText("REF-" + (System.currentTimeMillis() % 10000000));
            lblInputKedua.setVisible(false);
            txtInputKedua.setVisible(false);
        }
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabelTitle = new javax.swing.JLabel();
        jLabelTagihan = new javax.swing.JLabel();
        lblTotalTagihan = new javax.swing.JLabel();
        jLabelMetode = new javax.swing.JLabel();
        cbMetode = new javax.swing.JComboBox<>();
        lblInputUtama = new javax.swing.JLabel();
        txtInputUtama = new javax.swing.JTextField();
        lblInputKedua = new javax.swing.JLabel();
        txtInputKedua = new javax.swing.JTextField();
        btnKonfirmasiLunas = new javax.swing.JButton();
        btnBatal = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Toko Sinar Mart - Pembayaran");
        setResizable(false);
        getContentPane().setBackground(new Color(255, 255, 255));

        jLabelTitle.setFont(new java.awt.Font("Segoe UI", 1, 22)); 
        jLabelTitle.setForeground(COLOR_PRIMARY);
        jLabelTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelTitle.setText("PEMBAYARAN TRANSAKSI");

        jLabelTagihan.setFont(new java.awt.Font("Segoe UI", 1, 14)); 
        jLabelTagihan.setForeground(COLOR_TEXT_DARK);
        jLabelTagihan.setText("Total Tagihan:");

        lblTotalTagihan.setFont(new java.awt.Font("Segoe UI", 1, 18)); 
        lblTotalTagihan.setForeground(COLOR_DANGER);
        lblTotalTagihan.setText("Rp 0");

        jLabelMetode.setFont(new java.awt.Font("Segoe UI", 1, 13)); 
        jLabelMetode.setForeground(COLOR_TEXT_DARK);
        jLabelMetode.setText("Metode Pembayaran:");

        cbMetode.setFont(new java.awt.Font("Segoe UI", 0, 13));
        cbMetode.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tunai", "QRIS", "Transfer Bank" }));
        cbMetode.addActionListener(this::cbMetodeActionPerformed);

        lblInputUtama.setFont(new java.awt.Font("Segoe UI", 1, 13)); 
        lblInputUtama.setForeground(COLOR_TEXT_DARK);
        lblInputUtama.setText("Nominal Uang Diterima (Rp):");

        txtInputUtama.setFont(new java.awt.Font("Segoe UI", 1, 15)); 
        txtInputUtama.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtInputUtamaKeyReleased(evt);
            }
        });

        lblInputKedua.setFont(new java.awt.Font("Segoe UI", 1, 13)); 
        lblInputKedua.setForeground(COLOR_TEXT_DARK);
        lblInputKedua.setText("Kembalian (Rp):");

        txtInputKedua.setEditable(false);
        txtInputKedua.setFont(new java.awt.Font("Segoe UI", 1, 15)); 
        txtInputKedua.setForeground(COLOR_PRIMARY);
        txtInputKedua.setText("0");

        btnKonfirmasiLunas.setBackground(COLOR_PRIMARY);
        btnKonfirmasiLunas.setFont(new java.awt.Font("Segoe UI", 1, 14)); 
        btnKonfirmasiLunas.setForeground(new java.awt.Color(255, 255, 255));
        btnKonfirmasiLunas.setText("Konfirmasi Lunas");
        btnKonfirmasiLunas.setFocusPainted(false);
        btnKonfirmasiLunas.addActionListener(this::btnKonfirmasiLunasActionPerformed);

        btnBatal.setBackground(COLOR_SECONDARY);
        btnBatal.setFont(new java.awt.Font("Segoe UI", 1, 13)); 
        btnBatal.setForeground(new java.awt.Color(255, 255, 255));
        btnBatal.setText("Batal");
        btnBatal.setFocusPainted(false);
        btnBatal.addActionListener(this::btnBatalActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabelTitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelTagihan)
                        .addGap(18, 18, 18)
                        .addComponent(lblTotalTagihan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jLabelMetode)
                    .addComponent(cbMetode, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblInputUtama)
                    .addComponent(txtInputUtama)
                    .addComponent(lblInputKedua)
                    .addComponent(txtInputKedua)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnKonfirmasiLunas, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnBatal, javax.swing.GroupLayout.DEFAULT_SIZE, 140, Short.MAX_VALUE)))
                .addGap(35, 35, 35))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabelTitle)
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelTagihan)
                    .addComponent(lblTotalTagihan))
                .addGap(18, 18, 18)
                .addComponent(jLabelMetode)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbMetode, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblInputUtama)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtInputUtama, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblInputKedua)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtInputKedua, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnKonfirmasiLunas, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBatal, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(30, Short.MAX_VALUE))
        );

        pack();
    }                        

    private void cbMetodeActionPerformed(java.awt.event.ActionEvent evt) {                                         
        aturTampilanMetode();
    }                                        

    private void txtInputUtamaKeyReleased(java.awt.event.KeyEvent evt) {                                          
        String metode = (String) cbMetode.getSelectedItem();
        if ("Tunai".equalsIgnoreCase(metode)) {
            try {
                String val = txtInputUtama.getText().trim();
                if (val.isEmpty()) {
                    txtInputKedua.setText("0");
                    txtInputKedua.setForeground(COLOR_PRIMARY);
                    return;
                }
                double uang = Double.parseDouble(val);
                double selisih = uang - transaksi.getTotalAkhir();
                if (selisih >= 0) {
                    txtInputKedua.setText(String.format("%,.0f", selisih));
                    txtInputKedua.setForeground(COLOR_PRIMARY);
                } else {
                    txtInputKedua.setText("Kurang: Rp " + String.format("%,.0f", Math.abs(selisih)));
                    txtInputKedua.setForeground(COLOR_DANGER);
                }
            } catch (NumberFormatException ignore) {
                txtInputKedua.setText("Input angka tidak valid");
                txtInputKedua.setForeground(COLOR_DANGER);
            }
        }
    }                                         

    private void btnKonfirmasiLunasActionPerformed(java.awt.event.ActionEvent evt) {                                                   
        if (transaksi == null) return;

        String metode = (String) cbMetode.getSelectedItem();
        Pembayaran p;

        try {
            if ("Tunai".equalsIgnoreCase(metode)) {
                String val = txtInputUtama.getText().trim();
                if (val.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Masukkan nominal uang tunai yang diterima!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                double uangDiterima = Double.parseDouble(val);
                p = new PembayaranTunai(uangDiterima);
            } else {
                String noRef = txtInputUtama.getText().trim();
                p = new PembayaranNonTunai(metode, noRef);
            }

            service.selesaikanTransaksi(transaksi, p);

            Struk struk = new Struk(transaksi);
            try {
                File dirStruk = new File(System.getProperty("user.dir") + File.separator + "struk");
                File savedStruk = struk.simpanKeFile(dirStruk.getAbsolutePath());
                System.out.println("[STRUK] Tersimpan di: " + savedStruk.getAbsolutePath());
            } catch (Exception ex) {
                System.err.println("[STRUK WARNING] " + ex.getMessage());
            }

            String pesan = "Pembayaran Berhasil Dicatat!\n" +
                           "No Transaksi: " + transaksi.getNoTransaksi() + "\n" +
                           "Total: Rp " + String.format("%,.0f", transaksi.getTotalAkhir()) + "\n" +
                           "Status Kirim: " + (transaksi.getStatusKirim().equals("TERKIRIM") ? "Terkirim ke Server" : "Tersimpan di Antrean Offline");

            if (p instanceof PembayaranTunai) {
                pesan += "\nKembalian: Rp " + String.format("%,.0f", ((PembayaranTunai) p).getKembalian());
            }

            JOptionPane.showMessageDialog(this, pesan, "Transaksi Lunas", JOptionPane.INFORMATION_MESSAGE);

            if (parentForm != null) {
                parentForm.onTransaksiLunas(transaksi);
            }
            this.dispose();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Nominal pembayaran harus berupa angka valid!", "Kesalahan Input", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validasi Pembayaran Ditolak", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal memproses pembayaran: " + ex.getMessage(), "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }                                                  

    private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {                                         
        this.dispose();
    }                                        

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new FormPembayaran().setVisible(true));
    }

    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnKonfirmasiLunas;
    private javax.swing.JComboBox<String> cbMetode;
    private javax.swing.JLabel jLabelMetode;
    private javax.swing.JLabel jLabelTagihan;
    private javax.swing.JLabel jLabelTitle;
    private javax.swing.JLabel lblInputKedua;
    private javax.swing.JLabel lblInputUtama;
    private javax.swing.JLabel lblTotalTagihan;
    private javax.swing.JTextField txtInputKedua;
    private javax.swing.JTextField txtInputUtama;
}