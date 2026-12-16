package petadoption.service;

import java.time.LocalDate;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import petadoption.exception.DataTidakDitemukanException;
import petadoption.exception.HewanTidakTersediaException;
import petadoption.exception.ValidasiException;
import petadoption.model.BisaDivaksin;
import petadoption.model.Hewan;
import petadoption.model.enums.JenisHewan;
import petadoption.model.enums.JenisKelamin;
import petadoption.model.enums.StatusHewan;
import petadoption.model.hewan.Anjing;
import petadoption.model.hewan.Burung;
import petadoption.model.hewan.Hamster;
import petadoption.model.hewan.Ikan;
import petadoption.model.hewan.Kelinci;
import petadoption.model.hewan.Kucing;
import petadoption.model.hewan.KuraKura;
import petadoption.model.hewan.Ular;
import petadoption.repository.Repository;

public class HewanService {

    private final Repository<Hewan> repo;
    private final IdGenerator idGenerator = new IdGenerator("H");

    public HewanService(Repository<Hewan> repo) {
        this.repo = repo;
    }

    public Hewan tambahHewan(JenisHewan jenis, String nama, JenisKelamin jenisKelamin,
                             int umurBulan, double beratKg) throws ValidasiException {
        Hewan hewan = buatHewan(idGenerator.lihatBerikutnya(), jenis, nama,
                jenisKelamin, umurBulan, beratKg);
        idGenerator.konfirmasi();
        repo.simpan(hewan);
        return hewan;
    }

    public Hewan ubahHewan(String id, String nama, JenisKelamin jenisKelamin,
                           int umurBulan, double beratKg)
            throws DataTidakDitemukanException, ValidasiException {
        Hewan hewan = cariById(id);
        buatHewan(id, hewan.getJenis(), nama, jenisKelamin, umurBulan, beratKg);
        hewan.setNama(nama);
        hewan.setJenisKelamin(jenisKelamin);
        hewan.setUmurBulan(umurBulan);
        hewan.setBeratKg(beratKg);
        return hewan;
    }

    public void hapusHewan(String id)
            throws DataTidakDitemukanException, HewanTidakTersediaException {
        Hewan hewan = cariById(id);
        if (hewan.getStatus() != StatusHewan.TERSEDIA) {
            throw new HewanTidakTersediaException(hewan, "dihapus");
        }
        repo.hapus(id);
    }

    public Hewan cariById(String id) throws DataTidakDitemukanException {
        return repo.cariById(id)
                .orElseThrow(() -> new DataTidakDitemukanException("Hewan", id));
    }

    public List<Hewan> semuaHewan() {
        return repo.semua();
    }

    public List<Hewan> hewanTersedia() {
        return filterByStatus(StatusHewan.TERSEDIA);
    }

    public List<Hewan> filterByStatus(StatusHewan status) {
        return repo.semua().stream()
                .filter(h -> h.getStatus() == status)
                .collect(Collectors.toList());
    }

    public List<Hewan> filterByJenis(JenisHewan jenis) {
        return repo.semua().stream()
                .filter(h -> h.getJenis() == jenis)
                .collect(Collectors.toList());
    }

    public List<Hewan> cariByNama(String kataKunci) {
        if (kataKunci == null || kataKunci.isBlank()) {
            return semuaHewan();
        }
        String kunci = kataKunci.trim().toLowerCase();
        return repo.semua().stream()
                .filter(h -> h.getNama().toLowerCase().contains(kunci))
                .collect(Collectors.toList());
    }

    public Map<StatusHewan, Integer> hitungPerStatus() {
        Map<StatusHewan, Integer> hasil = new EnumMap<>(StatusHewan.class);
        for (StatusHewan status : StatusHewan.values()) {
            hasil.put(status, 0);
        }
        for (Hewan h : repo.semua()) {
            hasil.merge(h.getStatus(), 1, Integer::sum);
        }
        return hasil;
    }

    public void catatVaksin(String id, LocalDate tanggal)
            throws DataTidakDitemukanException, ValidasiException {
        Hewan hewan = cariById(id);
        if (tanggal == null || tanggal.isAfter(LocalDate.now())) {
            throw new ValidasiException("Tanggal vaksin tidak valid");
        }
        // Hanya hewan yang meng-implement BisaDivaksin yang bisa dicatat vaksinnya
        if (!(hewan instanceof BisaDivaksin bisaDivaksin)) {
            throw new ValidasiException(hewan.getJenis() + " tidak memiliki data vaksin");
        }
        bisaDivaksin.catatVaksin(tanggal);
        hewan.getRekamMedis().tambahCatatan(tanggal, "Vaksinasi", "");
    }

    public void tambahCatatanMedis(String id, LocalDate tanggal, String tindakan,
                                   String keterangan)
            throws DataTidakDitemukanException, ValidasiException {
        Hewan hewan = cariById(id);
        try {
            hewan.getRekamMedis().tambahCatatan(tanggal, tindakan, keterangan);
        } catch (IllegalArgumentException e) {
            throw new ValidasiException(e);
        }
    }

    private Hewan buatHewan(String id, JenisHewan jenis, String nama,
                            JenisKelamin jenisKelamin, int umurBulan, double beratKg)
            throws ValidasiException {
        if (jenis == null) {
            throw new ValidasiException("Jenis hewan wajib dipilih");
        }
        try {
            return switch (jenis) {
                case KUCING -> new Kucing(id, nama, jenisKelamin, umurBulan, beratKg);
                case ANJING -> new Anjing(id, nama, jenisKelamin, umurBulan, beratKg);
                case KELINCI -> new Kelinci(id, nama, jenisKelamin, umurBulan, beratKg);
                case HAMSTER -> new Hamster(id, nama, jenisKelamin, umurBulan, beratKg);
                case BURUNG -> new Burung(id, nama, jenisKelamin, umurBulan, beratKg);
                case IKAN -> new Ikan(id, nama, jenisKelamin, umurBulan, beratKg);
                case ULAR -> new Ular(id, nama, jenisKelamin, umurBulan, beratKg);
                case KURA_KURA -> new KuraKura(id, nama, jenisKelamin, umurBulan, beratKg);
            };
        } catch (IllegalArgumentException e) {
            throw new ValidasiException(e);
        }
    }
}
