package petadoption.service;

import java.util.List;
import java.util.stream.Collectors;
import petadoption.exception.DataTidakDitemukanException;
import petadoption.exception.HewanTidakTersediaException;
import petadoption.exception.ValidasiException;
import petadoption.model.Adopter;
import petadoption.model.Hewan;
import petadoption.model.PengajuanAdopsi;
import petadoption.model.enums.StatusHewan;
import petadoption.model.enums.StatusPengajuan;
import petadoption.repository.Repository;

public class PengajuanService {

    private final Repository<PengajuanAdopsi> repo;
    private final HewanService hewanService;
    private final AdopterService adopterService;
    private final IdGenerator idGenerator = new IdGenerator("P");

    public PengajuanService(Repository<PengajuanAdopsi> repo, HewanService hewanService,
                            AdopterService adopterService) {
        this.repo = repo;
        this.hewanService = hewanService;
        this.adopterService = adopterService;
    }

    public PengajuanAdopsi ajukan(String adopterId, String hewanId)
            throws DataTidakDitemukanException, HewanTidakTersediaException {
        Adopter adopter = adopterService.cariById(adopterId);
        Hewan hewan = hewanService.cariById(hewanId);
        if (hewan.getStatus() != StatusHewan.TERSEDIA) {
            throw new HewanTidakTersediaException(hewan, "diajukan");
        }
        PengajuanAdopsi pengajuan = new PengajuanAdopsi(idGenerator.lihatBerikutnya(), adopter, hewan);
        idGenerator.konfirmasi();
        hewan.setStatus(StatusHewan.DIPROSES);
        repo.simpan(pengajuan);
        return pengajuan;
    }

    public void setujui(String pengajuanId)
            throws DataTidakDitemukanException, ValidasiException {
        PengajuanAdopsi pengajuan = cariById(pengajuanId);
        try {
            // Model menolak kalau pengajuan sudah pernah diputuskan
            pengajuan.setujui();
        } catch (IllegalStateException e) {
            throw new ValidasiException(e);
        }
        pengajuan.getHewan().setStatus(StatusHewan.DIADOPSI);
        pengajuan.getAdopter().tambahHewanDiadopsi(pengajuan.getHewan());
    }

    public void tolak(String pengajuanId, String alasan)
            throws DataTidakDitemukanException, ValidasiException {
        PengajuanAdopsi pengajuan = cariById(pengajuanId);
        try {
            pengajuan.tolak(alasan);
        } catch (IllegalArgumentException | IllegalStateException e) {
            throw new ValidasiException(e);
        }
        pengajuan.getHewan().setStatus(StatusHewan.TERSEDIA);
    }

    public PengajuanAdopsi cariById(String id) throws DataTidakDitemukanException {
        return repo.cariById(id)
                .orElseThrow(() -> new DataTidakDitemukanException("Pengajuan", id));
    }

    public List<PengajuanAdopsi> semuaPengajuan() {
        return repo.semua();
    }

    public List<PengajuanAdopsi> filterByStatus(StatusPengajuan status) {
        return repo.semua().stream()
                .filter(p -> p.getStatus() == status)
                .collect(Collectors.toList());
    }

    public int jumlahMenunggu() {
        return filterByStatus(StatusPengajuan.MENUNGGU).size();
    }
}
