package petadoption.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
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
import petadoption.gui.tablemodel.AdopterTableModel;
import petadoption.model.Adopter;
import petadoption.model.Hewan;
import petadoption.service.AdopterService;

public class AdopterFrame extends JFrame {

    private final AdopterService adopterService = AppContext.getInstance().getAdopterService();
    private final AdopterTableModel tableModel = new AdopterTableModel();
    private String idTerpilih;

    private final JTextField txtNik = new JTextField(18);
    private final JTextField txtNama = new JTextField();
    private final JTextField txtHp = new JTextField();
    private final JTextArea txtAlamat = new JTextArea(3, 18);
    private final JTextField txtCari = new JTextField(14);

    private final JButton btnDaftar = new JButton("Daftar");
    private final JButton btnUbah = new JButton("Ubah");
    private final JButton btnHapus = new JButton("Hapus");
    private final JButton btnBersihkan = new JButton("Bersihkan");
    private final JButton btnCari = new JButton("Cari");

    private final JTable tabel = new JTable(tableModel);
    private final JTextArea txtHewanDiadopsi = new JTextArea(5, 20);

    public AdopterFrame() {
        super("Data Adopter");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        susunTampilan();
        pasangEvent();
        muatTabel();
        bersihkanForm();
        setSize(900, 540);
        setLocationRelativeTo(null);
    }

    private void susunTampilan() {
        txtAlamat.setLineWrap(true);
        txtAlamat.setWrapStyleWord(true);

        JPanel form = FormUtil.panelForm();
        form.setBorder(BorderFactory.createTitledBorder("Data adopter"));
        FormUtil.tambahBaris(form, 0, "NIK", txtNik);
        FormUtil.tambahBaris(form, 1, "Nama", txtNama);
        FormUtil.tambahBaris(form, 2, "No. HP", txtHp);
        FormUtil.tambahBaris(form, 3, "Alamat", new JScrollPane(txtAlamat));

        JPanel tombol = new JPanel(new GridLayout(0, 2, 6, 6));
        tombol.add(btnDaftar);
        tombol.add(btnUbah);
        tombol.add(btnHapus);
        tombol.add(btnBersihkan);

        txtHewanDiadopsi.setEditable(false);
        JScrollPane panelHewan = new JScrollPane(txtHewanDiadopsi);
        panelHewan.setBorder(BorderFactory.createTitledBorder("Hewan yang sudah diadopsi"));

        JPanel atas = new JPanel(new BorderLayout(0, 10));
        atas.add(form, BorderLayout.NORTH);
        atas.add(tombol, BorderLayout.CENTER);

        JPanel kiri = new JPanel(new BorderLayout(0, 10));
        kiri.add(atas, BorderLayout.NORTH);
        kiri.add(panelHewan, BorderLayout.CENTER);

        JPanel cari = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        cari.add(new JLabel("Cari nama:"));
        cari.add(txtCari);
        cari.add(btnCari);

        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.setRowHeight(24);
        tabel.getColumnModel().getColumn(0).setPreferredWidth(45);
        tabel.getColumnModel().getColumn(1).setPreferredWidth(130);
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
        btnDaftar.addActionListener(e -> daftarAdopter());
        btnUbah.addActionListener(e -> ubahAdopter());
        btnHapus.addActionListener(e -> hapusAdopter());
        btnBersihkan.addActionListener(e -> bersihkanForm());
        btnCari.addActionListener(e -> cariAdopter());
        txtCari.addActionListener(e -> cariAdopter());
        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                tampilkanBarisTerpilih();
            }
        });
    }

    // ===== Event handler: ambil input -> panggil service -> tampilkan hasil =====

    private void daftarAdopter() {
        try {
            Adopter adopter = adopterService.tambahAdopter(
                    txtNik.getText(), txtNama.getText(), txtHp.getText(), txtAlamat.getText());
            muatTabel();
            bersihkanForm();
            FormUtil.tampilkanInfo(this, "Adopter " + adopter.getNama() + " terdaftar dengan ID " + adopter.getId());
        } catch (PetAdoptionException e) {
            FormUtil.tampilkanError(this, e);
        }
    }

    private void ubahAdopter() {
        try {
            adopterService.ubahAdopter(idTerpilih,
                    txtNik.getText(), txtNama.getText(), txtHp.getText(), txtAlamat.getText());
            muatTabel();
            bersihkanForm();
            FormUtil.tampilkanInfo(this, "Data adopter diperbarui");
        } catch (PetAdoptionException e) {
            FormUtil.tampilkanError(this, e);
        }
    }

    private void hapusAdopter() {
        int jawab = JOptionPane.showConfirmDialog(this, "Hapus adopter " + idTerpilih + "?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (jawab != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            adopterService.hapusAdopter(idTerpilih);
            muatTabel();
            bersihkanForm();
            FormUtil.tampilkanInfo(this, "Adopter dihapus");
        } catch (PetAdoptionException e) {
            FormUtil.tampilkanError(this, e);
        }
    }

    private void cariAdopter() {
        tableModel.setData(adopterService.cariByNama(txtCari.getText()));
    }

    // ===== Bantuan tampilan =====

    private void muatTabel() {
        tableModel.setData(adopterService.semuaAdopter());
    }

    private void tampilkanBarisTerpilih() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) {
            return;
        }
        Adopter a = tableModel.getAt(baris);
        idTerpilih = a.getId();
        txtNik.setText(a.getNik());
        txtNama.setText(a.getNama());
        txtHp.setText(a.getNoTelepon());
        txtAlamat.setText(a.getAlamat());

        StringBuilder daftar = new StringBuilder();
        for (Hewan h : a.getHewanDiadopsi()) {
            daftar.append("- ").append(h.getId()).append(" ").append(h.getNama())
                    .append(" (").append(h.getJenis()).append(")\n");
        }
        txtHewanDiadopsi.setText(daftar.length() == 0 ? "Belum ada hewan yang diadopsi." : daftar.toString());
        aturTombol(true);
    }

    private void bersihkanForm() {
        idTerpilih = null;
        tabel.clearSelection();
        txtNik.setText("");
        txtNama.setText("");
        txtHp.setText("");
        txtAlamat.setText("");
        txtHewanDiadopsi.setText("Klik salah satu baris tabel untuk melihat hewan yang diadopsi.");
        aturTombol(false);
    }

    private void aturTombol(boolean adaTerpilih) {
        btnDaftar.setEnabled(!adaTerpilih);
        btnUbah.setEnabled(adaTerpilih);
        btnHapus.setEnabled(adaTerpilih);
    }
}