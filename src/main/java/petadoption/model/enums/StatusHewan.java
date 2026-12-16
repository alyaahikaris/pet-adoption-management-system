package petadoption.model.enums;

public enum StatusHewan {
    TERSEDIA("Tersedia"),
    DIPROSES("Diproses"),
    DIADOPSI("Diadopsi");

    private final String label;

    StatusHewan(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }
}