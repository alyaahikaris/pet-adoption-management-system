package petadoption.gui.tablemodel;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import petadoption.model.Adopter;

public class AdopterTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {
            "ID", "NIK", "Nama", "No. Telepon", "Alamat", "Jumlah Hewan"
    };

    private List<Adopter> data = new ArrayList<>();

    public void setData(List<Adopter> data) {
        this.data = new ArrayList<>(data);
        fireTableDataChanged();
    }

    public Adopter getAt(int row) {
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
        Adopter a = data.get(row);
        return switch (column) {
            case 0 -> a.getId();
            case 1 -> a.getNik();
            case 2 -> a.getNama();
            case 3 -> a.getNoTelepon();
            case 4 -> a.getAlamat();
            case 5 -> a.getHewanDiadopsi().size();
            default -> "";
        };
    }
}