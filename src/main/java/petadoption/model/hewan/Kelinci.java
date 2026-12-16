package petadoption.model.hewan;

import java.time.LocalDate;
import petadoption.model.BisaDivaksin;
import petadoption.model.Hewan;
import petadoption.model.enums.JenisHewan;
import petadoption.model.enums.JenisKelamin;

public class Kelinci extends Hewan implements BisaDivaksin {

    private boolean sudahDivaksin;
    private LocalDate tanggalVaksinTerakhir;

    public Kelinci(String id, String nama, JenisKelamin jenisKelamin,
                   int umurBulan, double beratKg) {
        super(id, nama, JenisHewan.KELINCI, jenisKelamin, umurBulan, beratKg);
    }

    @Override
    public double hitungBiayaAdopsi() {
        double biaya = BIAYA_DASAR + 30000;
        if (sudahDivaksin) {
            biaya += 25000;
        }
        return biaya;
    }

    @Override
    public String getInfoPerawatan() {
        return "Beri rumput/hay tanpa batas, sayur segar, bersihkan kandang tiap hari.";
    }

    @Override
    public boolean isSudahDivaksin() { return sudahDivaksin; }

    @Override
    public void setSudahDivaksin(boolean sudahDivaksin) {
        this.sudahDivaksin = sudahDivaksin;
    }

    @Override
    public LocalDate getTanggalVaksinTerakhir() { return tanggalVaksinTerakhir; }

    @Override
    public void catatVaksin(LocalDate tanggal) {
        this.tanggalVaksinTerakhir = tanggal;
        this.sudahDivaksin = true;
    }
}