package petadoption.exception;

public class DataTidakDitemukanException extends PetAdoptionException {

    public DataTidakDitemukanException(String namaData, String id) {
        super(namaData + " dengan ID " + id + " tidak ditemukan");
    }
}
