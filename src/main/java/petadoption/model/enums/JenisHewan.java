package petadoption.model.enums;

public enum JenisHewan {
    KUCING("Kucing"),
    ANJING("Anjing"),
    KELINCI("Kelinci"),
    HAMSTER("Hamster"),
    BURUNG("Burung"),
    IKAN("Ikan"),
    ULAR("Ular"),
    KURA_KURA("Kura-kura");

    private final String label;

    JenisHewan(String label) {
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