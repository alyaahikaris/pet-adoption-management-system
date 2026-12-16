package petadoption.gui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import petadoption.app.AppContext;
import petadoption.model.enums.StatusHewan;
import petadoption.service.HewanService;
import petadoption.service.PengajuanService;

public class MenuUtamaFrame extends JFrame {

    private final HewanService hewanService = AppContext.getInstance().getHewanService();
    private final PengajuanService pengajuanService = AppContext.getInstance().getPengajuanService();

    private final JLabel lblTersedia = buatLabelStatistik();
    private final JLabel lblDiproses = buatLabelStatistik();
    private final JLabel lblDiadopsi = buatLabelStatistik();
    private final JLabel lblMenunggu = buatLabelStatistik();

    private final JButton btnHewan = new JButton("Data Hewan");
    private final JButton btnAdopter = new JButton("Data Adopter");
    private final JButton btnPengajuan = new JButton("Pengajuan Adopsi");

    public MenuUtamaFrame() {
        super("Pet Adoption Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        susunTampilan();
        pasangEvent();
        muatStatistik();
        pack();
        setLocationRelativeTo(null);
    }

    private void susunTampilan() {
        JLabel lblJudul = new JLabel("Pet Adoption Management System", SwingConstants.CENTER);
        lblJudul.setFont(lblJudul.getFont().deriveFont(Font.BOLD, 20f));
        JLabel lblSubjudul = new JLabel("Sistem pengelolaan adopsi hewan shelter", SwingConstants.CENTER);

        JPanel panelJudul = new JPanel(new GridLayout(2, 1, 0, 4));
        panelJudul.add(lblJudul);
        panelJudul.add(lblSubjudul);

        JPanel panelStatistik = new JPanel(new GridLayout(2, 2, 10, 10));
        panelStatistik.setBorder(BorderFactory.createTitledBorder("Ringkasan"));
        panelStatistik.add(lblTersedia);
        panelStatistik.add(lblDiproses);
        panelStatistik.add(lblDiadopsi);
        panelStatistik.add(lblMenunggu);

        JPanel panelTombol = new JPanel(new GridLayout(3, 1, 0, 8));
        panelTombol.add(btnHewan);
        panelTombol.add(btnAdopter);
        panelTombol.add(btnPengajuan);

        JPanel isi = new JPanel(new BorderLayout(0, 16));
        isi.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
        isi.add(panelJudul, BorderLayout.NORTH);
        isi.add(panelStatistik, BorderLayout.CENTER);
        isi.add(panelTombol, BorderLayout.SOUTH);
        setContentPane(isi);
    }

    private void pasangEvent() {
        btnHewan.addActionListener(e -> bukaForm(new HewanFrame()));
        btnAdopter.addActionListener(e -> bukaForm(new AdopterFrame()));
        btnPengajuan.addActionListener(e -> bukaForm(new PengajuanFrame()));

        // Statistik dimuat ulang setiap kali menu utama kembali aktif
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowActivated(WindowEvent e) {
                muatStatistik();
            }
        });
    }

    // Membuka form lain; saat form itu ditutup, ringkasan di menu utama ikut diperbarui
    private void bukaForm(JFrame form) {
       form.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
             muatStatistik();
            }
        });
        form.setVisible(true);
    }
    private void muatStatistik() {
        Map<StatusHewan, Integer> jumlah = hewanService.hitungPerStatus();
        lblTersedia.setText("Hewan tersedia: " + jumlah.get(StatusHewan.TERSEDIA));
        lblDiproses.setText("Hewan diproses: " + jumlah.get(StatusHewan.DIPROSES));
        lblDiadopsi.setText("Hewan diadopsi: " + jumlah.get(StatusHewan.DIADOPSI));
        lblMenunggu.setText("Pengajuan menunggu: " + pengajuanService.jumlahMenunggu());
    }

    private static JLabel buatLabelStatistik() {
        JLabel label = new JLabel("-", SwingConstants.CENTER);
        label.setFont(label.getFont().deriveFont(14f));
        return label;
    }
}