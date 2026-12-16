package petadoption.exception;

public class ValidasiException extends PetAdoptionException {

    public ValidasiException(String message) {
        super(message);
    }

    public ValidasiException(RuntimeException cause) {
        super(cause.getMessage(), cause);
    }
}
