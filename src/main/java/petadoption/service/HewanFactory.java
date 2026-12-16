package petadoption.service;

import java.util.EnumMap;
import java.util.Map;
import petadoption.exception.ValidasiException;
import petadoption.model.Hewan;
import petadoption.model.enums.JenisHewan;
import petadoption.model.enums.JenisKelamin;
import petadoption.model.hewan.Anjing;
import petadoption.model.hewan.Burung;
import petadoption.model.hewan.Hamster;
import petadoption.model.hewan.Ikan;
import petadoption.model.hewan.Kelinci;
import petadoption.model.hewan.Kucing;
import petadoption.model.hewan.KuraKura;
import petadoption.model.hewan.Ular;

// Membuat objek subclass Hewan yang sesuai dengan JenisHewan yang dipilih di GUI.
// Open/Closed: untuk jenis hewan baru cukup daftarkan pembuatnya,
// method buat() dan HewanService tidak perlu diubah.
public class HewanFactory {

    // Bentuk constructor yang sama di semua subclass Hewan
    @FunctionalInterface
    public interface PembuatHewan {
        Hewan buat(String id, String nama, JenisKelamin jenisKelamin,
                   int umurBulan, double beratKg);
    }

    private final Map<JenisHewan, PembuatHewan> daftarPembuat = new EnumMap<>(JenisHewan.class);

    public HewanFactory() {
        // Constructor reference: Kucing::new sama dengan (id, nama, ...) -> new Kucing(id, nama, ...)
        daftarkan(JenisHewan.KUCING, Kucing::new);
        daftarkan(JenisHewan.ANJING, Anjing::new);
        daftarkan(JenisHewan.KELINCI, Kelinci::new);
        daftarkan(JenisHewan.HAMSTER, Hamster::new);
        daftarkan(JenisHewan.BURUNG, Burung::new);
        daftarkan(JenisHewan.IKAN, Ikan::new);
        daftarkan(JenisHewan.ULAR, Ular::new);
        daftarkan(JenisHewan.KURA_KURA, KuraKura::new);
    }

    public final void daftarkan(JenisHewan jenis, PembuatHewan pembuat) {
        daftarPembuat.put(jenis, pembuat);
    }

    public Hewan buat(JenisHewan jenis, String id, String nama, JenisKelamin jenisKelamin,
                      int umurBulan, double beratKg) throws ValidasiException {
        if (jenis == null) {
            throw new ValidasiException("Jenis hewan wajib dipilih");
        }
        PembuatHewan pembuat = daftarPembuat.get(jenis);
        if (pembuat == null) {
            throw new ValidasiException("Jenis hewan " + jenis + " belum didukung");
        }
        try {
            return pembuat.buat(id, nama, jenisKelamin, umurBulan, beratKg);
        } catch (IllegalArgumentException e) {
            // Pesan validasi dari model diteruskan apa adanya ke GUI
            throw new ValidasiException(e);
        }
    }
}
