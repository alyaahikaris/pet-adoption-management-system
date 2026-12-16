package petadoption.gui.tablemodel;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import petadoption.model.Hewan;

public class HewanTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {
            "ID", "Nama", "Jenis", "Kelamin", "Umur (bulan)",
            "Berat (kg)", "Status", "Biaya Adopsi"
    };

    private List<Hewan> data = new ArrayList<>();

    public void setData(List<Hewan> data) {
        this.data = new ArrayList<>(data);
        fireTableDataChanged();
    }

    public Hewan getAt(int row) {
        return data.get(row);
    }

    @Override
    public int getRowCount() { return data.size(); }

    @Override
    public int getColumnCount() { return KOLOM.length; }

    @Override
    public String getColumnName(int column) { return KOLOM[column]; }

    @Override
    public Object getValueAt(int row, int column) {
        Hewan h = data.get(row);
        return switch (column) {
            case 0 -> h.getId();
            case 1 -> h.getNama();
            case 2 -> h.getJenis();
            case 3 -> h.getJenisKelamin();
            case 4 -> h.getUmurBulan();
            case 5 -> h.getBeratKg();
            case 6 -> h.getStatus();
            // Dipanggil lewat tipe Hewan: hasilnya beda per jenis (polymorphism)
            case 7 -> String.format("Rp %,.0f", h.hitungBiayaAdopsi());
            default -> "";
        };
    }
}