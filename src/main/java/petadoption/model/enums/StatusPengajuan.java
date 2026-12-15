package petadoption.model.enums;

public enum StatusPengajuan {
    MENUNGGU("Menunggu"),
    DISETUJUI("Disetujui"),
    DITOLAK("Ditolak");

    private final String label;

    StatusPengajuan(String label) {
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