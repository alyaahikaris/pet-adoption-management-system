package petadoption.gui.tablemodel;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import petadoption.model.PengajuanAdopsi;

public class PengajuanTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {
            "ID", "Adopter", "Hewan", "Tanggal", "Status", "Alasan Penolakan"
    };

    private List<PengajuanAdopsi> data = new ArrayList<>();

    public void setData(List<PengajuanAdopsi> data) {
        this.data = new ArrayList<>(data);
        fireTableDataChanged();
    }

    public PengajuanAdopsi getAt(int row) {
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
        PengajuanAdopsi p = data.get(row);
        return switch (column) {
            case 0 -> p.getId();
            case 1 -> p.getAdopter().getNama();
            case 2 -> p.getHewan().getNama() + " (" + p.getHewan().getJenis() + ")";
            case 3 -> p.getTanggalPengajuan();
            case 4 -> p.getStatus();
            case 5 -> p.getAlasanPenolakan() == null ? "-" : p.getAlasanPenolakan();
            default -> "";
        };
    }
}