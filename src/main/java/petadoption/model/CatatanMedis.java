package petadoption.model;

import java.time.LocalDate;

public class CatatanMedis {

    private final LocalDate tanggal;
    private final String tindakan;
    private final String keterangan;

    public CatatanMedis(LocalDate tanggal, String tindakan, String keterangan) {
        if (tanggal == null) {
            throw new IllegalArgumentException("Tanggal catatan tidak boleh kosong");
        }
        if (tindakan == null || tindakan.isBlank()) {
            throw new IllegalArgumentException("Tindakan tidak boleh kosong");
        }
        this.tanggal = tanggal;
        this.tindakan = tindakan.trim();
        this.keterangan = keterangan == null ? "" : keterangan.trim();
    }

    public LocalDate getTanggal() { return tanggal; }

    public String getTindakan() { return tindakan; }

    public String getKeterangan() { return keterangan; }

    @Override
    public String toString() {
        return tanggal + " - " + tindakan;
    }
}