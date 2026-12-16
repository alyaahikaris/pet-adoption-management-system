package petadoption.model.hewan;

import petadoption.model.Hewan;
import petadoption.model.enums.JenisHewan;
import petadoption.model.enums.JenisKelamin;

public class Burung extends Hewan {

    public Burung(String id, String nama, JenisKelamin jenisKelamin,
                  int umurBulan, double beratKg) {
        super(id, nama, JenisHewan.BURUNG, jenisKelamin, umurBulan, beratKg);
    }

    @Override
    public double hitungBiayaAdopsi() {
        return BIAYA_DASAR + 40000;
    }

    @Override
    public String getInfoPerawatan() {
        return "Sediakan sangkar luas, biji-bijian dan buah, jemur pagi hari.";
    }
}