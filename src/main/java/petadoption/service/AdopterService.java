package petadoption.service;

import java.util.List;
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
        pastikanNikBelumDipakai(nik, null);
        idGenerator.konfirmasi();
        repo.simpan(adopter);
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
        pastikanNikBelumDipakai(nik, id);
        adopter.setNik(nik);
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

    private void pastikanNikBelumDipakai(String nik, String idDikecualikan)
            throws DataDuplikatException {
        for (Adopter a : repo.semua()) {
            if (a.getNik().equals(nik) && !a.getId().equals(idDikecualikan)) {
                throw new DataDuplikatException("NIK " + nik
                        + " sudah terdaftar atas nama " + a.getNama());
            }
        }
    }
}
