package petadoption.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RekamMedis {

    private final List<CatatanMedis> daftarCatatan = new ArrayList<>();

    // CatatanMedis dibuat di dalam RekamMedis, jadi tidak ada di luar rekam medis ini
    public void tambahCatatan(LocalDate tanggal, String tindakan, String keterangan) {
        daftarCatatan.add(new CatatanMedis(tanggal, tindakan, keterangan));
    }

    public List<CatatanMedis> getDaftarCatatan() {
        return Collections.unmodifiableList(daftarCatatan);
    }

    public int getJumlahCatatan() {
        return daftarCatatan.size();
    }
}