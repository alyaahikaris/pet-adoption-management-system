package petadoption.model;

import petadoption.model.enums.JenisHewan;
import petadoption.model.enums.JenisKelamin;
import petadoption.model.enums.StatusHewan;

public abstract class Hewan implements Identifiable {

    protected static final double BIAYA_DASAR = 50000;

    private final String id;
    private String nama;
    private final JenisHewan jenis;
    private JenisKelamin jenisKelamin;
    private int umurBulan;
    private double beratKg;
    private StatusHewan status;
    private final RekamMedis rekamMedis = new RekamMedis();

    protected Hewan(String id, String nama, JenisHewan jenis,
                    JenisKelamin jenisKelamin, int umurBulan, double beratKg) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID hewan tidak boleh kosong");
        }
        this.id = id;
        this.jenis = jenis;
        setNama(nama);
        setJenisKelamin(jenisKelamin);
        setUmurBulan(umurBulan);
        setBeratKg(beratKg);
        this.status = StatusHewan.TERSEDIA;
    }

    // Setiap jenis hewan punya cara hitung dan perawatan sendiri
    public abstract double hitungBiayaAdopsi();

    public abstract String getInfoPerawatan();

    @Override
    public String getId() { return id; }

    public String getNama() { return nama; }

    public void setNama(String nama) {
        if (nama == null || nama.isBlank()) {
            throw new IllegalArgumentException("Nama hewan tidak boleh kosong");
        }
        this.nama = nama.trim();
    }

    public JenisHewan getJenis() { return jenis; }

    public JenisKelamin getJenisKelamin() { return jenisKelamin; }

    public void setJenisKelamin(JenisKelamin jenisKelamin) {
        if (jenisKelamin == null) {
            throw new IllegalArgumentException("Jenis kelamin wajib dipilih");
        }
        this.jenisKelamin = jenisKelamin;
    }

    public int getUmurBulan() { return umurBulan; }

    public void setUmurBulan(int umurBulan) {
        if (umurBulan < 0) {
            throw new IllegalArgumentException("Umur tidak boleh negatif");
        }
        this.umurBulan = umurBulan;
    }

    public double getBeratKg() { return beratKg; }

    public void setBeratKg(double beratKg) {
        if (beratKg <= 0) {
            throw new IllegalArgumentException("Berat harus lebih dari 0");
        }
        this.beratKg = beratKg;
    }

    public StatusHewan getStatus() { return status; }

    public void setStatus(StatusHewan status) {
        if (status == null) {
            throw new IllegalArgumentException("Status tidak boleh kosong");
        }
        this.status = status;
    }

    public RekamMedis getRekamMedis() { return rekamMedis; }
}