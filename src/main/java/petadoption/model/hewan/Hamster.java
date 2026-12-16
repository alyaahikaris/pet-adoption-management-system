package petadoption.model.hewan;

import petadoption.model.Hewan;
import petadoption.model.enums.JenisHewan;
import petadoption.model.enums.JenisKelamin;

public class Hamster extends Hewan {

    public Hamster(String id, String nama, JenisKelamin jenisKelamin,
                   int umurBulan, double beratKg) {
        super(id, nama, JenisHewan.HAMSTER, jenisKelamin, umurBulan, beratKg);
    }

    @Override
    public double hitungBiayaAdopsi() {
        return BIAYA_DASAR + 10000;
    }

    @Override
    public String getInfoPerawatan() {
        return "Sediakan roda putar, biji-bijian, ganti alas kandang tiap minggu.";
    }
}