package sinarmart.gui;

import sinarmart.model.Barang;
import sinarmart.service.KasirService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import java.util.List;

/**
 * JFrame Form Kelola Data Barang & Stok (Admin Gudang / Pemilik)
 * Updated with Modern Clean UI & Flat Button Style
 */
public class FormKelolaBarang extends javax.swing.JFrame {

    private final String namaPengguna;
    private final boolean dariPemilik;
    private final KasirService service = KasirService.getInstance();
    private DefaultTableModel modelTabel;

    // Palet Warna Senada: Tema Emerald / Modern Teal & Flat Design
    private final Color COLOR_PRIMARY = new Color(0, 128, 105);      // Hijau Emerald / Toska Tua
    private final Color COLOR_ACCENT = new Color(245, 247, 248);     // Abu-abu Sangat Muda (Background Panel)
    private final Color COLOR_TEXT_DARK = new Color(40, 40, 40);     // Hitam Arang untuk Teks
    private final Color COLOR_MUTED = new Color(108, 117, 125);      // Abu-abu Netral / Tombol Polos
    private final Color COLOR_DANGER = new Color(220, 53, 69);       // Merah Modern

    public FormKelolaBarang(String namaPengguna, boolean dariPemilik) {
        this.namaPengguna = (namaPengguna != null && !namaPengguna.isEmpty()) ? namaPengguna : "Agus Gudang";
        this.dariPemilik = dariPemilik;
        initComponents();
        lblPengguna.setText("User: " + this.namaPengguna);
        btnKembali.setVisible(this.dariPemilik);
        inisialisasi();
        setLocationRelativeTo(null);
    }

    public FormKelolaBarang(String namaPengguna) {
        this(namaPengguna, false);
    }

    public FormKelolaBarang() {
        this("Agus Gudang");
    }

    private void inisialisasi() {
        modelTabel = (DefaultTableModel) tblBarang.getModel();
        muatDataBarang("");
    }

    private void muatDataBarang(String keyword) {
        modelTabel.setRowCount(0);
        List<Barang> list = service.cariBarang(keyword);
        for (Barang b : list) {
            String status = b.isAktif() ? "Aktif" : "Non-Aktif";
            String stokStr = String.valueOf(b.getStok());
            if (b.isDibawahStokMin()) {
                stokStr += " (Menipis < " + b.getStokMin() + ")";
            }

            modelTabel.addRow(new Object[]{
                b.getKodeBarang(),
                b.getNamaBarang(),
                b.getKategori(),
                b.getSatuan(),
                String.format("%,.0f", b.getHargaBeli()),
                String.format("%,.0f", b.getHargaJual()),
                stokStr,
                status
            });
        }
    }

    private void resetForm() {
        txtKode.setText("");
        txtNama.setText("");
        txtSatuan.setText("");
        txtBeli.setText("");
        txtJual.setText("");
        spStok.setValue(0);
        spStokMin.setValue(5);
        txtKode.setEditable(true);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        panelTop = new javax.swing.JPanel();
        lblJudulMenu = new javax.swing.JLabel();
        btnKembali = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        lblPengguna = new javax.swing.JLabel();
        jLabelKode = new javax.swing.JLabel();
        txtKode = new javax.swing.JTextField();
        jLabelNama = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        jLabelKategori = new javax.swing.JLabel();
        cbKategori = new javax.swing.JComboBox<>();
        jLabelSatuan = new javax.swing.JLabel();
        txtSatuan = new javax.swing.JTextField();
        jLabelBeli = new javax.swing.JLabel();
        txtBeli = new javax.swing.JTextField();
        jLabelJual = new javax.swing.JLabel();
        txtJual = new javax.swing.JTextField();
        jLabelStok = new javax.swing.JLabel();
        spStok = new javax.swing.JSpinner();
        jLabelMin = new javax.swing.JLabel();
        spStokMin = new javax.swing.JSpinner();
        btnSimpan = new javax.swing.JButton();
        btnUbahStatus = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        jLabelPencarian = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        btnCariBarang = new javax.swing.JButton();
        jScrollPaneBarang = new javax.swing.JScrollPane();
        tblBarang = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Toko Sinar Mart - Kelola Data Barang");
        getContentPane().setBackground(new Color(255, 255, 255));

        panelTop.setBackground(COLOR_ACCENT);
        panelTop.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        lblJudulMenu.setFont(new java.awt.Font("Segoe UI", 1, 20)); 
        lblJudulMenu.setForeground(COLOR_PRIMARY);
        lblJudulMenu.setText("KELOLA DATA BARANG & STOK");

        // Tombol Atas (Flat / Polos)
        btnKembali.setBackground(COLOR_MUTED);
        btnKembali.setFont(new java.awt.Font("Segoe UI", 1, 12));
        btnKembali.setForeground(new java.awt.Color(255, 255, 255));
        btnKembali.setText("Kembali");
        btnKembali.setFocusPainted(false);
        btnKembali.addActionListener(this::btnKembaliActionPerformed);

        btnLogout.setBackground(COLOR_DANGER);
        btnLogout.setFont(new java.awt.Font("Segoe UI", 1, 12));
        btnLogout.setForeground(new java.awt.Color(255, 255, 255));
        btnLogout.setText("Logout");
        btnLogout.setFocusPainted(false);
        btnLogout.addActionListener(this::btnLogoutActionPerformed);

        lblPengguna.setFont(new java.awt.Font("Segoe UI", 1, 13)); 
        lblPengguna.setForeground(COLOR_TEXT_DARK);
        lblPengguna.setText("User: Agus Gudang");

        javax.swing.GroupLayout panelTopLayout = new javax.swing.GroupLayout(panelTop);
        panelTop.setLayout(panelTopLayout);
        panelTopLayout.setHorizontalGroup(
            panelTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTopLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblJudulMenu)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblPengguna, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(btnKembali, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        panelTopLayout.setVerticalGroup(
            panelTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTopLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(panelTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblJudulMenu)
                    .addComponent(btnKembali, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPengguna))
                .addContainerGap(10, Short.MAX_VALUE))
        );

        jLabelKode.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jLabelKode.setForeground(COLOR_TEXT_DARK);
        jLabelKode.setText("Kode Barang:");

        txtKode.setFont(new java.awt.Font("Segoe UI", 0, 13));

        jLabelNama.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jLabelNama.setForeground(COLOR_TEXT_DARK);
        jLabelNama.setText("Nama Barang:");

        txtNama.setFont(new java.awt.Font("Segoe UI", 0, 13));

        jLabelKategori.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jLabelKategori.setForeground(COLOR_TEXT_DARK);
        jLabelKategori.setText("Kategori:");

        cbKategori.setFont(new java.awt.Font("Segoe UI", 0, 13));
        cbKategori.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Sembako", "Minuman", "Makanan Ringan", "Perlengkapan Mandi", "Kebutuhan Rumah Tangga" }));

        jLabelSatuan.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jLabelSatuan.setForeground(COLOR_TEXT_DARK);
        jLabelSatuan.setText("Satuan (Pcs/Botol/Sak):");

        txtSatuan.setFont(new java.awt.Font("Segoe UI", 0, 13));

        jLabelBeli.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jLabelBeli.setForeground(COLOR_TEXT_DARK);
        jLabelBeli.setText("Harga Beli (Rp):");

        txtBeli.setFont(new java.awt.Font("Segoe UI", 0, 13));

        jLabelJual.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jLabelJual.setForeground(COLOR_TEXT_DARK);
        jLabelJual.setText("Harga Jual (Rp):");

        txtJual.setFont(new java.awt.Font("Segoe UI", 0, 13));

        jLabelStok.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jLabelStok.setForeground(COLOR_TEXT_DARK);
        jLabelStok.setText("Stok:");

        spStok.setFont(new java.awt.Font("Segoe UI", 0, 13));
        spStok.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

        jLabelMin.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jLabelMin.setForeground(COLOR_TEXT_DARK);
        jLabelMin.setText("Batas Minimum:");

        spStokMin.setFont(new java.awt.Font("Segoe UI", 0, 13));
        spStokMin.setModel(new javax.swing.SpinnerNumberModel(5, 1, null, 1));

        // Tombol Aksi Form (Gaya Polos / Flat Button)
        btnSimpan.setBackground(COLOR_PRIMARY);
        btnSimpan.setFont(new java.awt.Font("Segoe UI", 1, 13)); 
        btnSimpan.setForeground(new java.awt.Color(255, 255, 255));
        btnSimpan.setText("Simpan");
        btnSimpan.setFocusPainted(false);
        btnSimpan.addActionListener(this::btnSimpanActionPerformed);

        btnUbahStatus.setBackground(COLOR_MUTED);
        btnUbahStatus.setFont(new java.awt.Font("Segoe UI", 1, 13)); 
        btnUbahStatus.setForeground(new java.awt.Color(255, 255, 255));
        btnUbahStatus.setText("Ubah Status");
        btnUbahStatus.setFocusPainted(false);
        btnUbahStatus.addActionListener(this::btnUbahStatusActionPerformed);

        btnReset.setBackground(new java.awt.Color(220, 224, 230));
        btnReset.setFont(new java.awt.Font("Segoe UI", 1, 13)); 
        btnReset.setForeground(COLOR_TEXT_DARK);
        btnReset.setText("Reset");
        btnReset.setFocusPainted(false);
        btnReset.addActionListener(this::btnResetActionPerformed);

        jLabelPencarian.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jLabelPencarian.setForeground(COLOR_TEXT_DARK);
        jLabelPencarian.setText("Pencarian:");

        txtCari.setFont(new java.awt.Font("Segoe UI", 0, 13));

        btnCariBarang.setBackground(COLOR_PRIMARY);
        btnCariBarang.setFont(new java.awt.Font("Segoe UI", 1, 12));
        btnCariBarang.setForeground(new java.awt.Color(255, 255, 255));
        btnCariBarang.setText("Cari");
        btnCariBarang.setFocusPainted(false);
        btnCariBarang.addActionListener(this::btnCariBarangActionPerformed);

        tblBarang.setFont(new java.awt.Font("Segoe UI", 0, 13));
        tblBarang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {
                "Kode", "Nama Barang", "Kategori", "Satuan", "Beli", "Jual", "Stok", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblBarang.setRowHeight(24);
        tblBarang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblBarangMouseClicked(evt);
            }
        });
        jScrollPaneBarang.setViewportView(tblBarang);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelTop, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabelKode)
                            .addComponent(txtKode)
                            .addComponent(jLabelNama)
                            .addComponent(txtNama)
                            .addComponent(jLabelKategori)
                            .addComponent(cbKategori, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabelSatuan)
                            .addComponent(txtSatuan)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabelBeli)
                                    .addComponent(txtBeli, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabelJual)
                                    .addComponent(txtJual, javax.swing.GroupLayout.DEFAULT_SIZE, 145, Short.MAX_VALUE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabelStok)
                                    .addComponent(spStok, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabelMin)
                                    .addComponent(spStokMin, javax.swing.GroupLayout.DEFAULT_SIZE, 145, Short.MAX_VALUE)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnUbahStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnReset, javax.swing.GroupLayout.DEFAULT_SIZE, 85, Short.MAX_VALUE)))
                        .addGap(20, 20, 20)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabelPencarian)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnCariBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 140, Short.MAX_VALUE))
                            .addComponent(jScrollPaneBarang))))
                .addGap(25, 25, 25))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(panelTop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelKode)
                    .addComponent(jLabelPencarian)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCariBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtKode, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelNama)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelKategori)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbKategori, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelSatuan)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtSatuan, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabelBeli)
                            .addComponent(jLabelJual))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtBeli, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtJual, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabelStok)
                            .addComponent(jLabelMin))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(spStok, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(spStokMin, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(15, 15, 15)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnUbahStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jScrollPaneBarang, javax.swing.GroupLayout.DEFAULT_SIZE, 395, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );

        pack();
    }                        

    private void btnCariBarangActionPerformed(java.awt.event.ActionEvent evt) {                                              
        muatDataBarang(txtCari.getText().trim());
    }                                             

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {                                          
        String kode = txtKode.getText().trim();
        String nama = txtNama.getText().trim();
        String kategori = (String) cbKategori.getSelectedItem();
        String satuan = txtSatuan.getText().trim();

        if (kode.isEmpty() || nama.isEmpty() || satuan.isEmpty() || txtBeli.getText().isEmpty() || txtJual.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Harap lengkapi semua kolom input barang!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            double beli = Double.parseDouble(txtBeli.getText().trim());
            double jual = Double.parseDouble(txtJual.getText().trim());
            int stok = (Integer) spStok.getValue();
            int min = (Integer) spStokMin.getValue();

            if (jual < beli) {
                JOptionPane.showMessageDialog(this, 
                    "Harga jual (Rp " + String.format("%,.0f", jual) + 
                    ") tidak boleh lebih rendah dari harga beli (Rp " + String.format("%,.0f", beli) + ")!", 
                    "Penetapan Harga Ditolak", 
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            Barang existing = service.getBarang(kode);
            boolean aktif = (existing != null) ? existing.isAktif() : true;

            Barang b = new Barang(kode, nama, kategori, satuan, beli, jual, stok, min, aktif);
            service.simpanBarang(b);

            JOptionPane.showMessageDialog(this, "Data barang '" + nama + "' berhasil disimpan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            muatDataBarang("");
            resetForm();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Harga beli dan harga jual harus berupa angka valid!", "Kesalahan Input", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }                                         

    private void btnUbahStatusActionPerformed(java.awt.event.ActionEvent evt) {                                              
        int row = tblBarang.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih salah satu barang di tabel untuk diubah statusnya!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String kode = (String) modelTabel.getValueAt(row, 0);
        Barang b = service.getBarang(kode);
        if (b != null) {
            b.setAktif(!b.isAktif());
            service.simpanBarang(b);
            String st = b.isAktif() ? "Diaktifkan" : "Dinonaktifkan";
            JOptionPane.showMessageDialog(this, "Barang " + b.getNamaBarang() + " berhasil " + st + "!", "Status Barang", JOptionPane.INFORMATION_MESSAGE);
            muatDataBarang("");
        }
    }                                             

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {                                         
        resetForm();
    }                                        

    private void tblBarangMouseClicked(java.awt.event.MouseEvent evt) {                                       
        int row = tblBarang.getSelectedRow();
        if (row >= 0) {
            String kode = (String) modelTabel.getValueAt(row, 0);
            Barang b = service.getBarang(kode);
            if (b != null) {
                txtKode.setText(b.getKodeBarang());
                txtKode.setEditable(false);
                txtNama.setText(b.getNamaBarang());
                cbKategori.setSelectedItem(b.getKategori());
                txtSatuan.setText(b.getSatuan());
                txtBeli.setText(String.format("%.0f", b.getHargaBeli()));
                txtJual.setText(String.format("%.0f", b.getHargaJual()));
                spStok.setValue(b.getStok());
                spStokMin.setValue(b.getStokMin());
            }
        }
    }                                      

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {                                           
        new FormLaporanPemilik(namaPengguna).setVisible(true);
        this.dispose();
    }                                          

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {                                          
        new FormLogin().setVisible(true);
        this.dispose();
    }                                         

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new FormKelolaBarang().setVisible(true));
    }

    private javax.swing.JButton btnCariBarang;
    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbahStatus;
    private javax.swing.JComboBox<String> cbKategori;
    private javax.swing.JLabel jLabelBeli;
    private javax.swing.JLabel jLabelJual;
    private javax.swing.JLabel jLabelKategori;
    private javax.swing.JLabel jLabelKode;
    private javax.swing.JLabel jLabelMin;
    private javax.swing.JLabel jLabelNama;
    private javax.swing.JLabel jLabelPencarian;
    private javax.swing.JLabel jLabelSatuan;
    private javax.swing.JLabel jLabelStok;
    private javax.swing.JScrollPane jScrollPaneBarang;
    private javax.swing.JLabel lblJudulMenu;
    private javax.swing.JLabel lblPengguna;
    private javax.swing.JPanel panelTop;
    private javax.swing.JSpinner spStok;
    private javax.swing.JSpinner spStokMin;
    private javax.swing.JTable tblBarang;
    private javax.swing.JTextField txtBeli;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtJual;
    private javax.swing.JTextField txtKode;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtSatuan;
}