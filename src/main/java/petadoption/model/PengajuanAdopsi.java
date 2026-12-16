package petadoption.model;

import java.time.LocalDate;
import petadoption.model.enums.StatusPengajuan;

public class PengajuanAdopsi implements Identifiable {

    private final String id;
    private final Adopter adopter;
    private final Hewan hewan;
    private final LocalDate tanggalPengajuan;
    private StatusPengajuan status;
    private String alasanPenolakan;

    public PengajuanAdopsi(String id, Adopter adopter, Hewan hewan) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID pengajuan tidak boleh kosong");
        }
        if (adopter == null || hewan == null) {
            throw new IllegalArgumentException("Adopter dan hewan wajib dipilih");
        }
        this.id = id;
        this.adopter = adopter;
        this.hewan = hewan;
        this.tanggalPengajuan = LocalDate.now();
        this.status = StatusPengajuan.MENUNGGU;
    }

    @Override
    public String getId() { return id; }

    public Adopter getAdopter() { return adopter; }

    public Hewan getHewan() { return hewan; }

    public LocalDate getTanggalPengajuan() { return tanggalPengajuan; }

    public StatusPengajuan getStatus() { return status; }

    public String getAlasanPenolakan() { return alasanPenolakan; }

    public void setujui() {
        pastikanMasihMenunggu();
        this.status = StatusPengajuan.DISETUJUI;
    }

    public void tolak(String alasan) {
        pastikanMasihMenunggu();
        if (alasan == null || alasan.isBlank()) {
            throw new IllegalArgumentException("Alasan penolakan wajib diisi");
        }
        this.status = StatusPengajuan.DITOLAK;
        this.alasanPenolakan = alasan.trim();
    }

    private void pastikanMasihMenunggu() {
        if (status != StatusPengajuan.MENUNGGU) {
            throw new IllegalStateException("Pengajuan sudah diputuskan: " + status);
        }
    }
}