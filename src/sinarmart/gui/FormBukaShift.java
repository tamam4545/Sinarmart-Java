package sinarmart.gui;

import sinarmart.model.Shift;
import sinarmart.service.KasirService;

import javax.swing.*;
import java.awt.Color;

/**
 * JFrame Form Buka Shift Kasir Sinar Mart
 * Updated with Modern Emerald & Clean UI Theme
 */
public class FormBukaShift extends javax.swing.JFrame {

    private final String namaKasir;
    private final boolean dariPemilik;
    private final KasirService service = KasirService.getInstance();

    // Palet Warna Senada: Tema Emerald / Modern Teal
    private final Color COLOR_PRIMARY = new Color(0, 128, 105);      // Hijau Emerald / Toska Tua
    private final Color COLOR_TEXT_DARK = new Color(40, 40, 40);     // Hitam Arang untuk Teks
    private final Color COLOR_MUTED = new Color(108, 117, 125);      // Abu-abu Subtitle / Tombol Batal
    private final Color COLOR_ACCENT = new Color(0, 51, 153);        // Biru untuk Nama Kasir

    public FormBukaShift(String namaKasir, boolean dariPemilik) {
        this.namaKasir = (namaKasir != null && !namaKasir.isEmpty()) ? namaKasir : "Rina";
        this.dariPemilik = dariPemilik;
        initComponents();
        lblNamaKasir.setText(this.namaKasir);
        setLocationRelativeTo(null);
    }

    public FormBukaShift(String namaKasir) {
        this(namaKasir, false);
    }

    public FormBukaShift() {
        this("Rina");
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabelTitle = new javax.swing.JLabel();
        jLabelSubtitle = new javax.swing.JLabel();
        jLabelKasir = new javax.swing.JLabel();
        lblNamaKasir = new javax.swing.JLabel();
        jLabelModal = new javax.swing.JLabel();
        txtModalAwal = new javax.swing.JTextField();
        btnBukaShift = new javax.swing.JButton();
        btnBatal = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Toko Sinar Mart - Buka Shift Kasir");
        setResizable(false);
        getContentPane().setBackground(new Color(255, 255, 255));

        jLabelTitle.setFont(new java.awt.Font("Segoe UI", 1, 22)); 
        jLabelTitle.setForeground(COLOR_PRIMARY);
        jLabelTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelTitle.setText("BUKA SHIFT KASIR");

        jLabelSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 12)); 
        jLabelSubtitle.setForeground(COLOR_MUTED);
        jLabelSubtitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelSubtitle.setText("Masukkan modal awal laci kas sebelum transaksi");

        jLabelKasir.setFont(new java.awt.Font("Segoe UI", 1, 13)); 
        jLabelKasir.setForeground(COLOR_TEXT_DARK);
        jLabelKasir.setText("Nama Kasir Bertugas:");

        lblNamaKasir.setFont(new java.awt.Font("Segoe UI", 1, 14)); 
        lblNamaKasir.setForeground(COLOR_ACCENT);
        lblNamaKasir.setText("Rina");

        jLabelModal.setFont(new java.awt.Font("Segoe UI", 1, 13)); 
        jLabelModal.setForeground(COLOR_TEXT_DARK);
        jLabelModal.setText("Modal Awal Kas di Laci (Rp)");

        txtModalAwal.setFont(new java.awt.Font("Segoe UI", 1, 15)); 
        txtModalAwal.setText("200000");

        btnBukaShift.setBackground(COLOR_PRIMARY);
        btnBukaShift.setFont(new java.awt.Font("Segoe UI", 1, 14)); 
        btnBukaShift.setForeground(new java.awt.Color(255, 255, 255));
        btnBukaShift.setText("Mulai Buka Shift");
        btnBukaShift.setFocusPainted(false);
        btnBukaShift.addActionListener(this::btnBukaShiftActionPerformed);

        btnBatal.setBackground(COLOR_MUTED);
        btnBatal.setFont(new java.awt.Font("Segoe UI", 1, 13)); 
        btnBatal.setForeground(new java.awt.Color(255, 255, 255));
        btnBatal.setText("Kembali ke Login");
        btnBatal.setFocusPainted(false);
        btnBatal.addActionListener(this::btnBatalActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabelTitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabelSubtitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabelKasir)
                    .addComponent(lblNamaKasir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabelModal)
                    .addComponent(txtModalAwal)
                    .addComponent(btnBukaShift, javax.swing.GroupLayout.DEFAULT_SIZE, 340, Short.MAX_VALUE)
                    .addComponent(btnBatal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(40, 40, 40))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jLabelTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabelSubtitle)
                .addGap(25, 25, 25)
                .addComponent(jLabelKasir)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblNamaKasir, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabelModal)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtModalAwal, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25)
                .addComponent(btnBukaShift, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnBatal, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
        );

        pack();
    }                        

    private void btnBukaShiftActionPerformed(java.awt.event.ActionEvent evt) {                                             
        try {
            double modal = Double.parseDouble(txtModalAwal.getText().trim());
            if (modal < 0) {
                JOptionPane.showMessageDialog(this, "Modal awal tidak boleh negatif!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Shift s = service.bukaShift(namaKasir, modal);
            JOptionPane.showMessageDialog(this, "Shift kasir berhasil dibuka dengan ID: " + s.getIdShift(), "Sukses", JOptionPane.INFORMATION_MESSAGE);

            new FormTransaksiKasir(namaKasir).setVisible(true);
            this.dispose();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Nominal modal awal harus berupa angka valid!", "Kesalahan Input", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Aturan Bisnis (Shift Ganda)", JOptionPane.WARNING_MESSAGE);
        }
    }                                            

    private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {                                         
        if (dariPemilik) {
            new FormLaporanPemilik(namaKasir).setVisible(true);
        } else {
            new FormLogin().setVisible(true);
        }
        this.dispose();
    }                                        

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new FormBukaShift("Rina").setVisible(true));
    }

    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnBukaShift;
    private javax.swing.JLabel jLabelKasir;
    private javax.swing.JLabel jLabelModal;
    private javax.swing.JLabel jLabelSubtitle;
    private javax.xml.transform.SourceLocator jLabelTitle_dummy; // placeholder if needed
    private javax.swing.JLabel jLabelTitle;
    private javax.swing.JLabel lblNamaKasir;
    private javax.swing.JTextField txtModalAwal;
}