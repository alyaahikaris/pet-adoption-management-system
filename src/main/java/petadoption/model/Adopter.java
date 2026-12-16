package petadoption.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Adopter implements Identifiable {

    private final String id;
    private String nik;
    private String nama;
    private String noTelepon;
    private String alamat;
    private final List<Hewan> hewanDiadopsi = new ArrayList<>();

    public Adopter(String id, String nik, String nama, String noTelepon, String alamat) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID adopter tidak boleh kosong");
        }
        this.id = id;
        setNik(nik);
        setNama(nama);
        setNoTelepon(noTelepon);
        setAlamat(alamat);
    }

    @Override
    public String getId() { return id; }

    public String getNik() { return nik; }

    public void setNik(String nik) {
        if (nik == null || !nik.matches("\\d{16}")) {
            throw new IllegalArgumentException("NIK harus 16 digit angka");
        }
        this.nik = nik;
    }

    public String getNama() { return nama; }

    public void setNama(String nama) {
        if (nama == null || nama.isBlank()) {
            throw new IllegalArgumentException("Nama adopter tidak boleh kosong");
        }
        this.nama = nama.trim();
    }

    public String getNoTelepon() { return noTelepon; }

    public void setNoTelepon(String noTelepon) {
        if (noTelepon == null || !noTelepon.matches("\\d{10,13}")) {
            throw new IllegalArgumentException("No. telepon harus 10-13 digit angka");
        }
        this.noTelepon = noTelepon;
    }

    public String getAlamat() { return alamat; }

    public void setAlamat(String alamat) {
        if (alamat == null || alamat.isBlank()) {
            throw new IllegalArgumentException("Alamat tidak boleh kosong");
        }
        this.alamat = alamat.trim();
    }

    // Hewan sudah ada sebelum diadopsi dan tetap ada walau adopter dihapus
    public void tambahHewanDiadopsi(Hewan hewan) {
        if (hewan == null) {
            throw new IllegalArgumentException("Hewan tidak boleh kosong");
        }
        hewanDiadopsi.add(hewan);
    }

    public List<Hewan> getHewanDiadopsi() {
        return Collections.unmodifiableList(hewanDiadopsi);
    }

    @Override
    public String toString() {
        return nama + " (" + nik + ")";
    }
}