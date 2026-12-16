package petadoption.model;

import java.time.LocalDate;

public interface BisaDivaksin {
    boolean isSudahDivaksin();

    void setSudahDivaksin(boolean sudahDivaksin);

    LocalDate getTanggalVaksinTerakhir();

    void catatVaksin(LocalDate tanggal);
}