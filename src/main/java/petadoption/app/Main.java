package petadoption.app;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import petadoption.gui.MenuUtamaFrame;

public class Main {

    public static void main(String[] args) {
        try {
            // Tampilan mengikuti gaya sistem operasi (Windows/macOS)
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Tema sistem tidak tersedia, memakai tema bawaan Java");
        }
        Thread.setDefaultUncaughtExceptionHandler((thread, e) ->
        javax.swing.JOptionPane.showMessageDialog(null,
                "Terjadi kesalahan tak terduga: " + e.getMessage(),
                "Error", javax.swing.JOptionPane.ERROR_MESSAGE));
        SwingUtilities.invokeLater(() -> new MenuUtamaFrame().setVisible(true));
    }
}