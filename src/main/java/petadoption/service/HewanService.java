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
import petadoption.repository.Repository;

public class HewanService {

    private final Repository<Hewan> repo;
    private final HewanFactory factory;
    private final IdGenerator idGenerator = new IdGenerator("H");

    public HewanService(Repository<Hewan> repo, HewanFactory factory) {
        this.repo = repo;
        this.factory = factory;
    }

    // Umur dan berat diterima sebagai teks dari form, konversi angkanya dilakukan di service
    public Hewan tambahHewan(JenisHewan jenis, String nama, JenisKelamin jenisKelamin,
                             String umurBulan, String beratKg) throws ValidasiException {
        int umur = parseUmur(umurBulan);
        double berat = parseBerat(beratKg);
        Hewan hewan = factory.buat(jenis, idGenerator.lihatBerikutnya(), nama,
                jenisKelamin, umur, berat);
        idGenerator.konfirmasi();
        repo.simpan(hewan);
        return hewan;
    }

    public Hewan ubahHewan(String id, String nama, JenisKelamin jenisKelamin,
                           String umurBulan, String beratKg)
            throws DataTidakDitemukanException, ValidasiException {
        Hewan hewan = cariById(id);
        int umur = parseUmur(umurBulan);
        double berat = parseBerat(beratKg);
        factory.buat(hewan.getJenis(), id, nama, jenisKelamin, umur, berat);
        hewan.setNama(nama);
        hewan.setJenisKelamin(jenisKelamin);
        hewan.setUmurBulan(umur);
        hewan.setBeratKg(berat);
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

    private int parseUmur(String teks) throws ValidasiException {
        if (teks == null || teks.isBlank()) {
            throw new ValidasiException("Umur wajib diisi");
        }
        try {
            int umur = Integer.parseInt(teks.trim());
            if (umur > 600) {
                throw new ValidasiException("Umur maksimal 600 bulan");
            }
            return umur;
        } catch (NumberFormatException e) {
            throw new ValidasiException("Umur harus berupa angka bulat (dalam bulan)");
        }
    }

    private double parseBerat(String teks) throws ValidasiException {
        if (teks == null || teks.isBlank()) {
            throw new ValidasiException("Berat wajib diisi");
        }
        try {
            // Koma maupun titik diterima sebagai pemisah desimal, misalnya 3,2 atau 3.2
            double berat = Double.parseDouble(teks.trim().replace(',', '.'));
            if (!Double.isFinite(berat) || berat > 500) {
                throw new ValidasiException("Berat harus berupa angka antara 0 dan 500 kg");
            }
            return berat;
        } catch (NumberFormatException e) {
            throw new ValidasiException("Berat harus berupa angka, misalnya 3,2");
        }
    }
}
