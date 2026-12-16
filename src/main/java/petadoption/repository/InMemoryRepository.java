package petadoption.repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import petadoption.model.Identifiable;

public class InMemoryRepository<T extends Identifiable> implements Repository<T> {

    private final Map<String, T> data = new LinkedHashMap<>();

    @Override
    public void simpan(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Data yang disimpan tidak boleh kosong");
        }
        data.put(item.getId(), item);
    }

    @Override
    public Optional<T> cariById(String id) {
        return Optional.ofNullable(data.get(id));
    }

    @Override
    public List<T> semua() {
        return new ArrayList<>(data.values());
    }

    @Override
    public boolean hapus(String id) {
        return data.remove(id) != null;
    }

    @Override
    public boolean ada(String id) {
        return data.containsKey(id);
    }

    @Override
    public int jumlah() {
        return data.size();
    }
}
