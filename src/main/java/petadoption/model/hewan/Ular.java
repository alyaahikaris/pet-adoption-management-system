package petadoption.model.hewan;

import petadoption.model.Hewan;
import petadoption.model.enums.JenisHewan;
import petadoption.model.enums.JenisKelamin;

public class Ular extends Hewan {

    public Ular(String id, String nama, JenisKelamin jenisKelamin,
                int umurBulan, double beratKg) {
        super(id, nama, JenisHewan.ULAR, jenisKelamin, umurBulan, beratKg);
    }

    @Override
    public double hitungBiayaAdopsi() {
        return BIAYA_DASAR + 250000;
    }

    @Override
    public String getInfoPerawatan() {
        return "Jaga suhu dan kelembapan terrarium, beri pakan hidup/beku seminggu sekali.";
    }
}