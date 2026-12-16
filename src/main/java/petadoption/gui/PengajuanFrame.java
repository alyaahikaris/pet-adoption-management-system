package petadoption.gui;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.GridLayout;
import java.util.Optional;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import petadoption.app.AppContext;
import petadoption.exception.PetAdoptionException;
import petadoption.gui.tablemodel.PengajuanTableModel;
import petadoption.model.Adopter;
import petadoption.model.Hewan;
import petadoption.model.Identifiable;
import petadoption.model.PengajuanAdopsi;
import petadoption.service.AdopterService;
import petadoption.service.HewanService;
import petadoption.service.PengajuanService;

public class PengajuanFrame extends JFrame {

    private final PengajuanService pengajuanService = AppContext.getInstance().getPengajuanService();
    private final AdopterService adopterService = AppContext.getInstance().getAdopterService();
    private final HewanService hewanService = AppContext.getInstance().getHewanService();
    private final PengajuanTableModel tableModel = new PengajuanTableModel();
    private String idTerpilih;

    private final JComboBox<Adopter> cbAdopter = new JComboBox<>();
    private final JComboBox<Hewan> cbHewan = new JComboBox<>();

    private final JButton btnAjukan = new JButton("Ajukan");
    private final JButton btnSetujui = new JButton("Setujui");
    private final JButton btnTolak = new JButton("Tolak");

    private final JTable tabel = new JTable(tableModel);

    public PengajuanFrame() {
        super("Pengajuan Adopsi");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        susunTampilan();
        pasangEvent();
        muatData();
        setSize(900, 520);
        setLocationRelativeTo(null);
    }

    private void susunTampilan() {
        // Hewan tidak punya toString(), jadi teks di combo box diatur lewat renderer
        cbHewan.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Hewan h) {
                    setText(h.getId() + " - " + h.getNama() + " (" + h.getJenis() + ")");
                }
                return this;
            }
        });

        JPanel form = FormUtil.panelForm();
        form.setBorder(BorderFactory.createTitledBorder("Pengajuan baru"));
        FormUtil.tambahBaris(form, 0, "Adopter", cbAdopter);
        FormUtil.tambahBaris(form, 1, "Hewan tersedia", cbHewan);

        JPanel tombolAjukan = new JPanel(new GridLayout(1, 1));
        tombolAjukan.add(btnAjukan);

        JPanel panelKeputusan = new JPanel(new GridLayout(0, 1, 6, 6));
        panelKeputusan.setBorder(BorderFactory.createTitledBorder("Keputusan admin"));
        panelKeputusan.add(btnSetujui);
        panelKeputusan.add(btnTolak);

        JPanel kiri = new JPanel(new BorderLayout(0, 10));
        kiri.add(form, BorderLayout.NORTH);
        kiri.add(tombolAjukan, BorderLayout.CENTER);
        kiri.add(panelKeputusan, BorderLayout.SOUTH);

        JPanel kiriAtas = new JPanel(new BorderLayout());
        kiriAtas.add(kiri, BorderLayout.NORTH);

        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.setRowHeight(24);
        tabel.getColumnModel().getColumn(0).setPreferredWidth(45);
        tabel.getColumnModel().getColumn(5).setPreferredWidth(150);
        JScrollPane panelTabel = new JScrollPane(tabel);
        panelTabel.setBorder(BorderFactory.createTitledBorder("Daftar pengajuan (pilih baris untuk memutuskan)"));

        JPanel isi = new JPanel(new BorderLayout(12, 0));
        isi.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        isi.add(kiriAtas, BorderLayout.WEST);
        isi.add(panelTabel, BorderLayout.CENTER);
        setContentPane(isi);
    }

    private void pasangEvent() {
        btnAjukan.addActionListener(e -> ajukan());
        btnSetujui.addActionListener(e -> setujui());
        btnTolak.addActionListener(e -> tolak());
        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                pilihPengajuan();
            }
        });
    }

    // ===== Event handler: ambil input -> panggil service -> tampilkan hasil =====

    private void ajukan() {
        try {
            PengajuanAdopsi p = pengajuanService.ajukan(idDari(cbAdopter), idDari(cbHewan));
            muatData();
            FormUtil.tampilkanInfo(this, "Pengajuan " + p.getId() + " dibuat. Status hewan "
                    + p.getHewan().getNama() + " sekarang " + p.getHewan().getStatus());
        } catch (PetAdoptionException e) {
            FormUtil.tampilkanError(this, e);
        }
    }

    private void setujui() {
        try {
            pengajuanService.setujui(idTerpilih);
            muatData();
            FormUtil.tampilkanInfo(this, "Pengajuan disetujui. Hewan tercatat milik adopter.");
        } catch (PetAdoptionException e) {
            FormUtil.tampilkanError(this, e);
        }
    }

    private void tolak() {
        String alasan = JOptionPane.showInputDialog(this, "Alasan penolakan:",
                "Tolak pengajuan", JOptionPane.QUESTION_MESSAGE);
        try {
            pengajuanService.tolak(idTerpilih, alasan);
            muatData();
            FormUtil.tampilkanInfo(this, "Pengajuan ditolak. Hewan kembali tersedia.");
        } catch (PetAdoptionException e) {
            FormUtil.tampilkanError(this, e);
        }
    }

    // ===== Bantuan tampilan =====

    private void muatData() {
        tableModel.setData(pengajuanService.semuaPengajuan());
        cbAdopter.setModel(new DefaultComboBoxModel<>(adopterService.semuaAdopter().toArray(new Adopter[0])));
        cbHewan.setModel(new DefaultComboBoxModel<>(hewanService.hewanTersedia().toArray(new Hewan[0])));
        idTerpilih = null;
        btnSetujui.setEnabled(false);
        btnTolak.setEnabled(false);
    }

    private void pilihPengajuan() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) {
            return;
        }
        idTerpilih = tableModel.getAt(baris).getId();
        btnSetujui.setEnabled(true);
        btnTolak.setEnabled(true);
    }

    // ID item yang dipilih di combo box, atau teks kosong jika combo box kosong
    private static String idDari(JComboBox<? extends Identifiable> combo) {
        return Optional.ofNullable((Identifiable) combo.getSelectedItem())
                .map(Identifiable::getId)
                .orElse("");
    }
}