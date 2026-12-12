package laundry.view;

import laundry.model.*;
import laundry.service.LaundryService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainFrame extends JFrame {
    private LaundryService service;
    private String roleAktif;

    private JTextField txtIdOrder, txtNama, txtJumlah;
    private JComboBox<String> cbJenis;
    private JCheckBox chkExpress;
    private JButton btnSimpan, btnSelesai, btnHapus, btnCetakNota, btnLogout;
    private JTable tabelOrder;
    private DefaultTableModel tableModel;
    private JLabel lblTotalPendapatan;
    private JPanel panelTabel, panelAdminAksi;

    public MainFrame(String roleAktif) {
        this.roleAktif = roleAktif;
        this.service = new LaundryService();

        setTitle("Sistem Manajemen Laundry Express - Role: " + roleAktif);
        setSize(750, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- PANEL ATAS: HEADER & LOGOUT ---
        JPanel panelAtas = new JPanel(new BorderLayout());
        panelAtas.setBorder(BorderFactory.createEmptyBorder(10, 15, 5, 15));
        JLabel lblWelcome = new JLabel("Selamat Datang, " + roleAktif);
        lblWelcome.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnLogout = new JButton("Logout");
        panelAtas.add(lblWelcome, BorderLayout.WEST);
        panelAtas.add(btnLogout, BorderLayout.EAST);
        add(panelAtas, BorderLayout.NORTH);

        // --- PANEL KIRI: FORM INPUT ORDER ---
        JPanel panelForm = new JPanel(new GridLayout(6, 2, 8, 8));
        panelForm.setBorder(BorderFactory.createTitledBorder("Buat Order Laundry"));
        panelForm.setPreferredSize(new Dimension(300, 0));

        panelForm.add(new JLabel("ID Order:"));
        txtIdOrder = new JTextField("ORD-" + (service.getSemuaOrder().size() + 1));
        panelForm.add(txtIdOrder);

        panelForm.add(new JLabel("Nama Pelanggan:"));
        txtNama = new JTextField();
        panelForm.add(txtNama);

        panelForm.add(new JLabel("Jenis Layanan:"));
        cbJenis = new JComboBox<>(new String[]{"Cuci Kiloan", "Cuci Satuan"});
        panelForm.add(cbJenis);

        panelForm.add(new JLabel("Berat (Kg) / Item:"));
        txtJumlah = new JTextField();
        panelForm.add(txtJumlah);

        panelForm.add(new JLabel("Layanan Express:"));
        chkExpress = new JCheckBox("Ya (+Rp 10.000)");
        panelForm.add(chkExpress);

        panelForm.add(new JLabel(""));
        btnSimpan = new JButton("Simpan Order");
        panelForm.add(btnSimpan);

        add(panelForm, BorderLayout.WEST);

        // --- PANEL TENGAH: TABEL DATA ORDER (KHUSUS ADMIN) ---
        panelTabel = new JPanel(new BorderLayout(5, 5));
        panelTabel.setBorder(BorderFactory.createTitledBorder("Daftar Order Masuk"));

        String[] kolom = {"ID", "Pelanggan", "Layanan", "Express", "Total Biaya", "Status"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelOrder = new JTable(tableModel);
        panelTabel.add(new JScrollPane(tabelOrder), BorderLayout.CENTER);

        // --- PANEL AKSI ADMIN DI BAWAH TABEL ---
        panelAdminAksi = new JPanel(new BorderLayout());
        JPanel panelTombolAksi = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnSelesai = new JButton("Tandai Selesai");
        btnHapus = new JButton("Hapus Order");
        btnCetakNota = new JButton("Lihat Nota");
        panelTombolAksi.add(btnSelesai);
        panelTombolAksi.add(btnHapus);
        panelTombolAksi.add(btnCetakNota);

        lblTotalPendapatan = new JLabel("Total Pendapatan: Rp 0");
        lblTotalPendapatan.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblTotalPendapatan.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));

        panelAdminAksi.add(panelTombolAksi, BorderLayout.WEST);
        panelAdminAksi.add(lblTotalPendapatan, BorderLayout.EAST);
        panelTabel.add(panelAdminAksi, BorderLayout.SOUTH);

        add(panelTabel, BorderLayout.CENTER);

        // Event Listeners
        btnSimpan.addActionListener(e -> simpanOrder());
        btnLogout.addActionListener(e -> logout());

        btnSelesai.addActionListener(e -> {
            int row = tabelOrder.getSelectedRow();
            if (row != -1) {
                service.ubahStatusSelesai(row);
                refreshTabel();
            } else {
                JOptionPane.showMessageDialog(this, "Pilih baris order terlebih dahulu!");
            }
        });

        btnHapus.addActionListener(e -> {
            int row = tabelOrder.getSelectedRow();
            if (row != -1) {
                service.hapusOrder(row);
                refreshTabel();
            } else {
                JOptionPane.showMessageDialog(this, "Pilih baris order terlebih dahulu!");
            }
        });

        btnCetakNota.addActionListener(e -> {
            int row = tabelOrder.getSelectedRow();
            if (row != -1) {
                LayananLaundry order = service.getSemuaOrder().get(row);
                JOptionPane.showMessageDialog(this, order.cetakNota(), "Nota Transaksi", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Pilih baris order terlebih dahulu!");
            }
        });

        aturHakAkses();
        refreshTabel();
    }

    private void aturHakAkses() {
        if (roleAktif.equals("CLIENT")) {
            panelTabel.setVisible(false);
            setSize(340, 350);
            setLocationRelativeTo(null);
        } else {
            panelTabel.setVisible(true);
        }
    }

    private void simpanOrder() {
        try {
            String id = txtIdOrder.getText().trim();
            String nama = txtNama.getText().trim();
            boolean express = chkExpress.isSelected();
            String jenis = (String) cbJenis.getSelectedItem();

            if (id.isEmpty() || nama.isEmpty() || txtJumlah.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Semua kolom harus diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }

            LayananLaundry orderBaru;
            if (jenis.equals("Cuci Kiloan")) {
                double berat = Double.parseDouble(txtJumlah.getText().trim());
                orderBaru = new CuciKiloan(id, nama, express, berat);
            } else {
                int item = Integer.parseInt(txtJumlah.getText().trim());
                orderBaru = new CuciSatuan(id, nama, express, item);
            }

            service.tambahOrder(orderBaru);
            JOptionPane.showMessageDialog(this, "Order berhasil disimpan!\n\n" + orderBaru.cetakNota(), "Sukses", JOptionPane.INFORMATION_MESSAGE);

            // Reset Form
            txtIdOrder.setText("ORD-" + (service.getSemuaOrder().size() + 1));
            txtNama.setText("");
            txtJumlah.setText("");
            chkExpress.setSelected(false);

            refreshTabel();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Masukkan angka yang valid untuk berat/jumlah item!", "Error Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshTabel() {
        tableModel.setRowCount(0);
        for (LayananLaundry o : service.getSemuaOrder()) {
            Object[] baris = {
                o.getIdOrder(),
                o.getNamaPelanggan(),
                o.getJenisLayanan(),
                o.isExpress() ? "Ya" : "Tidak",
                "Rp " + String.format("%,.0f", o.hitungBiaya()),
                o.getStatus()
            };
            tableModel.addRow(baris);
        }
        lblTotalPendapatan.setText("Total Pendapatan: Rp " + String.format("%,.0f", service.hitungTotalPendapatan()));
    }

    private void logout() {
        new LoginFrame().setVisible(true);
        dispose();
    }
}
