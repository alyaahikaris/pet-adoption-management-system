package petadoption.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import petadoption.exception.DataDuplikatException;
import petadoption.exception.DataTidakDitemukanException;
import petadoption.exception.ValidasiException;
import petadoption.model.Adopter;
import petadoption.model.PengajuanAdopsi;
import petadoption.model.enums.StatusPengajuan;
import petadoption.repository.Repository;

public class AdopterService {

    private final Repository<Adopter> repo;
    private final Repository<PengajuanAdopsi> pengajuanRepo;
    private final IdGenerator idGenerator = new IdGenerator("A");
    // HashSet: cek NIK kembar cukup dengan contains(), tanpa memeriksa adopter satu per satu
    private final Set<String> nikTerdaftar = new HashSet<>();

    public AdopterService(Repository<Adopter> repo, Repository<PengajuanAdopsi> pengajuanRepo) {
        this.repo = repo;
        this.pengajuanRepo = pengajuanRepo;
    }

    public Adopter tambahAdopter(String nik, String nama, String noTelepon, String alamat)
            throws ValidasiException, DataDuplikatException {
        Adopter adopter;
        try {
            adopter = new Adopter(idGenerator.lihatBerikutnya(), nik, nama, noTelepon, alamat);
        } catch (IllegalArgumentException e) {
            throw new ValidasiException(e);
        }
        if (nikTerdaftar.contains(adopter.getNik())) {
            throw new DataDuplikatException("NIK " + nik + " sudah terdaftar");
        }
        idGenerator.konfirmasi();
        repo.simpan(adopter);
        nikTerdaftar.add(adopter.getNik());
        return adopter;
    }

    public Adopter ubahAdopter(String id, String nik, String nama, String noTelepon,
                               String alamat)
            throws DataTidakDitemukanException, ValidasiException, DataDuplikatException {
        Adopter adopter = cariById(id);
        try {
            // Validasi lewat objek sementara supaya data lama tidak setengah berubah
            new Adopter(id, nik, nama, noTelepon, alamat);
        } catch (IllegalArgumentException e) {
            throw new ValidasiException(e);
        }
        String nikLama = adopter.getNik();
        // NIK milik adopter itu sendiri tidak dianggap kembar
        if (!nik.equals(nikLama) && nikTerdaftar.contains(nik)) {
            throw new DataDuplikatException("NIK " + nik + " sudah terdaftar");
        }
        adopter.setNik(nik);
        nikTerdaftar.remove(nikLama);
        nikTerdaftar.add(nik);
        adopter.setNama(nama);
        adopter.setNoTelepon(noTelepon);
        adopter.setAlamat(alamat);
        return adopter;
    }

    public void hapusAdopter(String id)
            throws DataTidakDitemukanException, ValidasiException {
        Adopter adopter = cariById(id);
        boolean punyaPengajuan = pengajuanRepo.semua().stream()
                .anyMatch(p -> p.getAdopter() == adopter);
        if (punyaPengajuan) {
            throw new ValidasiException("Adopter " + adopter.getNama()
                    + " tidak bisa dihapus karena memiliki data pengajuan");
        }
        repo.hapus(id);
        nikTerdaftar.remove(adopter.getNik());
    }

    public Adopter cariById(String id) throws DataTidakDitemukanException {
        return repo.cariById(id)
                .orElseThrow(() -> new DataTidakDitemukanException("Adopter", id));
    }

    public List<Adopter> semuaAdopter() {
        return repo.semua();
    }

    public List<Adopter> cariByNama(String kataKunci) {
        if (kataKunci == null || kataKunci.isBlank()) {
            return semuaAdopter();
        }
        String kunci = kataKunci.trim().toLowerCase();
        return repo.semua().stream()
                .filter(a -> a.getNama().toLowerCase().contains(kunci))
                .collect(Collectors.toList());
    }

    public boolean punyaPengajuanMenunggu(Adopter adopter) {
        return pengajuanRepo.semua().stream()
                .anyMatch(p -> p.getAdopter() == adopter
                        && p.getStatus() == StatusPengajuan.MENUNGGU);
    }
}
