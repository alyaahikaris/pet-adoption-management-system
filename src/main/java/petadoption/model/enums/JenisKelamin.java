package petadoption.model.enums;

public enum JenisKelamin {
    JANTAN("Jantan"),
    BETINA("Betina");

    private final String label;

    JenisKelamin(String label) {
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