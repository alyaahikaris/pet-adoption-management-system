package petadoption.exception;

import petadoption.model.Hewan;

public class HewanTidakTersediaException extends PetAdoptionException {

    public HewanTidakTersediaException(Hewan hewan, String aksi) {
        super("Hewan " + hewan.getNama() + " tidak bisa " + aksi
                + " karena statusnya " + hewan.getStatus());
    }
}
