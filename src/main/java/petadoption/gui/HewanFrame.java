package petadoption.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.time.LocalDate;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import petadoption.app.AppContext;
import petadoption.exception.PetAdoptionException;
import petadoption.gui.tablemodel.HewanTableModel;
import petadoption.model.Hewan;
import petadoption.model.enums.JenisHewan;
import petadoption.model.enums.JenisKelamin;
import petadoption.service.HewanService;

public class HewanFrame extends JFrame {

    private final HewanService hewanService = AppContext.getInstance().getHewanService();
    private final HewanTableModel tableModel = new HewanTableModel();
    private String idTerpilih;

    private final JComboBox<JenisHewan> cbJenis = new JComboBox<>(JenisHewan.values());
    private final JTextField txtNama = new JTextField(18);
    private final JComboBox<JenisKelamin> cbKelamin = new JComboBox<>(JenisKelamin.values());
    private final JTextField txtUmur = new JTextField();
    private final JTextField txtBerat = new JTextField();
    private final JTextField txtCari = new JTextField(14);

    private final JButton btnTambah = new JButton("Tambah");
    private final JButton btnUbah = new JButton("Ubah");
    private final JButton btnHapus = new JButton("Hapus");
    private final JButton btnVaksin = new JButton("Catat Vaksin");
    private final JButton btnBersihkan = new JButton("Bersihkan");
    private final JButton btnCari = new JButton("Cari");

    private final JTable tabel = new JTable(tableModel);
    private final JTextArea txtInfo = new JTextArea(5, 20);

    public HewanFrame() {
        super("Data Hewan");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        susunTampilan();
        pasangEvent();
        muatTabel();
        bersihkanForm();
        setSize(900, 560);
        setLocationRelativeTo(null);
    }

    private void susunTampilan() {
        JPanel form = FormUtil.panelForm();
        form.setBorder(BorderFactory.createTitledBorder("Data hewan"));
        FormUtil.tambahBaris(form, 0, "Jenis", cbJenis);
        FormUtil.tambahBaris(form, 1, "Nama", txtNama);
        FormUtil.tambahBaris(form, 2, "Jenis kelamin", cbKelamin);
        FormUtil.tambahBaris(form, 3, "Umur (bulan)", txtUmur);
        FormUtil.tambahBaris(form, 4, "Berat (kg)", txtBerat);

        JPanel tombol = new JPanel(new GridLayout(0, 2, 6, 6));
        tombol.add(btnTambah);
        tombol.add(btnUbah);
        tombol.add(btnHapus);
        tombol.add(btnVaksin);
        tombol.add(btnBersihkan);

        txtInfo.setEditable(false);
        txtInfo.setLineWrap(true);
        txtInfo.setWrapStyleWord(true);
        JScrollPane panelInfo = new JScrollPane(txtInfo);
        panelInfo.setBorder(BorderFactory.createTitledBorder("Info perawatan"));

        JPanel atas = new JPanel(new BorderLayout(0, 10));
        atas.add(form, BorderLayout.NORTH);
        atas.add(tombol, BorderLayout.CENTER);

        JPanel kiri = new JPanel(new BorderLayout(0, 10));
        kiri.add(atas, BorderLayout.NORTH);
        kiri.add(panelInfo, BorderLayout.CENTER);

        JPanel cari = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        cari.add(new JLabel("Cari nama:"));
        cari.add(txtCari);
        cari.add(btnCari);

        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.setRowHeight(24);
        tabel.getColumnModel().getColumn(0).setPreferredWidth(45);
        tabel.getColumnModel().getColumn(4).setPreferredWidth(85);
        tabel.getColumnModel().getColumn(7).setPreferredWidth(110);
        JPanel kanan = new JPanel(new BorderLayout(0, 8));
        kanan.add(cari, BorderLayout.NORTH);
        kanan.add(new JScrollPane(tabel), BorderLayout.CENTER);

        JPanel isi = new JPanel(new BorderLayout(12, 0));
        isi.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        isi.add(kiri, BorderLayout.WEST);
        isi.add(kanan, BorderLayout.CENTER);
        setContentPane(isi);
    }

    private void pasangEvent() {
        btnTambah.addActionListener(e -> tambahHewan());
        btnUbah.addActionListener(e -> ubahHewan());
        btnHapus.addActionListener(e -> hapusHewan());
        btnVaksin.addActionListener(e -> catatVaksin());
        btnBersihkan.addActionListener(e -> bersihkanForm());
        btnCari.addActionListener(e -> cariHewan());
        txtCari.addActionListener(e -> cariHewan());
        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                tampilkanBarisTerpilih();
            }
        });
    }

    // ===== Event handler: ambil input -> panggil service -> tampilkan hasil =====

    private void tambahHewan() {
        try {
            Hewan hewan = hewanService.tambahHewan(
                    (JenisHewan) cbJenis.getSelectedItem(),
                    txtNama.getText(),
                    (JenisKelamin) cbKelamin.getSelectedItem(),
                    txtUmur.getText(),
                    txtBerat.getText());
            muatTabel();
            bersihkanForm();
            FormUtil.tampilkanInfo(this, "Hewan " + hewan.getNama() + " ditambahkan dengan ID " + hewan.getId());
        } catch (PetAdoptionException e) {
            FormUtil.tampilkanError(this, e);
        }
    }

    private void ubahHewan() {
        try {
            hewanService.ubahHewan(idTerpilih,
                    txtNama.getText(),
                    (JenisKelamin) cbKelamin.getSelectedItem(),
                    txtUmur.getText(),
                    txtBerat.getText());
            muatTabel();
            bersihkanForm();
            FormUtil.tampilkanInfo(this, "Data hewan diperbarui");
        } catch (PetAdoptionException e) {
            FormUtil.tampilkanError(this, e);
        }
    }

    private void hapusHewan() {
        int jawab = JOptionPane.showConfirmDialog(this, "Hapus hewan " + idTerpilih + "?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (jawab != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            hewanService.hapusHewan(idTerpilih);
            muatTabel();
            bersihkanForm();
            FormUtil.tampilkanInfo(this, "Hewan dihapus");
        } catch (PetAdoptionException e) {
            FormUtil.tampilkanError(this, e);
        }
    }

    private void catatVaksin() {
        try {
            hewanService.catatVaksin(idTerpilih, LocalDate.now());
            muatTabel();
            bersihkanForm();
            FormUtil.tampilkanInfo(this, "Vaksin dicatat hari ini");
        } catch (PetAdoptionException e) {
            FormUtil.tampilkanError(this, e);
        }
    }

    private void cariHewan() {
        tableModel.setData(hewanService.cariByNama(txtCari.getText()));
    }

    // ===== Bantuan tampilan =====

    private void muatTabel() {
        tableModel.setData(hewanService.semuaHewan());
    }

    // Mengisi form dan panel info dari baris tabel yang diklik
    private void tampilkanBarisTerpilih() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) {
            return;
        }
        Hewan h = tableModel.getAt(baris);
        idTerpilih = h.getId();
        cbJenis.setSelectedItem(h.getJenis());
        cbJenis.setEnabled(false);
        txtNama.setText(h.getNama());
        cbKelamin.setSelectedItem(h.getJenisKelamin());
        txtUmur.setText(String.valueOf(h.getUmurBulan()));
        txtBerat.setText(String.valueOf(h.getBeratKg()));
        // hitungBiayaAdopsi() dan getInfoPerawatan() dipanggil lewat tipe Hewan (polymorphism)
        txtInfo.setText(h.getNama() + " (" + h.getJenis() + ")\n"
                + String.format("Biaya adopsi: Rp %,.0f%n", h.hitungBiayaAdopsi())
                + "Catatan medis: " + h.getRekamMedis().getJumlahCatatan() + "\n"
                + "Perawatan: " + h.getInfoPerawatan());
        aturTombol(true);
    }

    private void bersihkanForm() {
        idTerpilih = null;
        tabel.clearSelection();
        cbJenis.setEnabled(true);
        cbJenis.setSelectedIndex(0);
        cbKelamin.setSelectedIndex(0);
        txtNama.setText("");
        txtUmur.setText("");
        txtBerat.setText("");
        txtInfo.setText("Klik salah satu baris tabel untuk melihat info perawatan.");
        aturTombol(false);
    }

    // Tambah aktif saat form kosong; Ubah, Hapus, dan Catat Vaksin aktif saat ada baris dipilih
    private void aturTombol(boolean adaTerpilih) {
        btnTambah.setEnabled(!adaTerpilih);
        btnUbah.setEnabled(adaTerpilih);
        btnHapus.setEnabled(adaTerpilih);
        btnVaksin.setEnabled(adaTerpilih);
    }
}