package petadoption.model.hewan;

import petadoption.model.Hewan;
import petadoption.model.enums.JenisHewan;
import petadoption.model.enums.JenisKelamin;

public class KuraKura extends Hewan {

    public KuraKura(String id, String nama, JenisKelamin jenisKelamin,
                    int umurBulan, double beratKg) {
        super(id, nama, JenisHewan.KURA_KURA, jenisKelamin, umurBulan, beratKg);
    }

    @Override
    public double hitungBiayaAdopsi() {
        return BIAYA_DASAR + 75000;
    }

    @Override
    public String getInfoPerawatan() {
        return "Sediakan area air dan area kering, lampu UV, beri sayur dan pelet.";
    }
}