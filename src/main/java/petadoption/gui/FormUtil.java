package petadoption.gui;

import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

// Bantuan tampilan yang dipakai bersama oleh semua form
final class FormUtil {

    private FormUtil() {
    }

    static JPanel panelForm() {
        return new JPanel(new GridBagLayout());
    }

    // Menambahkan satu baris "label : komponen" ke panel form
    static void tambahBaris(JPanel panel, int baris, String label, JComponent komponen) {
        GridBagConstraints kiri = new GridBagConstraints();
        kiri.gridx = 0;
        kiri.gridy = baris;
        kiri.anchor = GridBagConstraints.NORTHWEST;
        kiri.insets = new Insets(4, 0, 4, 10);
        panel.add(new JLabel(label), kiri);

        GridBagConstraints kanan = new GridBagConstraints();
        kanan.gridx = 1;
        kanan.gridy = baris;
        kanan.weightx = 1;
        kanan.fill = GridBagConstraints.HORIZONTAL;
        kanan.insets = new Insets(4, 0, 4, 0);
        panel.add(komponen, kanan);
    }

    static void tampilkanError(Component induk, Exception e) {
        JOptionPane.showMessageDialog(induk, e.getMessage(), "Gagal", JOptionPane.ERROR_MESSAGE);
    }

    static void tampilkanInfo(Component induk, String pesan) {
        JOptionPane.showMessageDialog(induk, pesan, "Berhasil", JOptionPane.INFORMATION_MESSAGE);
    }
}