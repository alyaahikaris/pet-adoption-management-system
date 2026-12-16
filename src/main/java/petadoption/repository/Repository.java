package petadoption.repository;

import java.util.List;
import java.util.Optional;
import petadoption.model.Identifiable;

public interface Repository<T extends Identifiable> {

    void simpan(T data);

    Optional<T> cariById(String id);

    List<T> semua();

    boolean hapus(String id);

    boolean ada(String id);

    int jumlah();
}
