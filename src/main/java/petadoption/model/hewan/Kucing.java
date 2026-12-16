package petadoption.model.hewan;

import java.time.LocalDate;
import petadoption.model.BisaDivaksin;
import petadoption.model.Hewan;
import petadoption.model.enums.JenisHewan;
import petadoption.model.enums.JenisKelamin;

public class Kucing extends Hewan implements BisaDivaksin {

    private boolean sudahDivaksin;
    private LocalDate tanggalVaksinTerakhir;

    public Kucing(String id, String nama, JenisKelamin jenisKelamin,
                  int umurBulan, double beratKg) {
        super(id, nama, JenisHewan.KUCING, jenisKelamin, umurBulan, beratKg);
    }

    @Override
    public double hitungBiayaAdopsi() {
        double biaya = BIAYA_DASAR + 100000;
        if (sudahDivaksin) {
            biaya += 50000;
        }
        return biaya;
    }

    @Override
    public String getInfoPerawatan() {
        return "Beri makan 2x sehari, sediakan litter box, vaksin rutin tiap tahun.";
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