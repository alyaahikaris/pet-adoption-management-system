package petadoption.model.hewan;

import petadoption.model.Hewan;
import petadoption.model.enums.JenisHewan;
import petadoption.model.enums.JenisKelamin;

public class Ikan extends Hewan {

    public Ikan(String id, String nama, JenisKelamin jenisKelamin,
                int umurBulan, double beratKg) {
        super(id, nama, JenisHewan.IKAN, jenisKelamin, umurBulan, beratKg);
    }

    @Override
    public double hitungBiayaAdopsi() {
        return BIAYA_DASAR;
    }

    @Override
    public String getInfoPerawatan() {
        return "Ganti air berkala, jaga suhu akuarium, beri pakan sekali atau dua kali sehari.";
    }
}