package petadoption.app;

import java.time.LocalDate;
import petadoption.exception.PetAdoptionException;
import petadoption.model.Adopter;
import petadoption.model.Hewan;
import petadoption.model.PengajuanAdopsi;
import petadoption.model.enums.JenisHewan;
import petadoption.model.enums.JenisKelamin;
import petadoption.repository.InMemoryRepository;
import petadoption.repository.Repository;
import petadoption.service.AdopterService;
import petadoption.service.HewanFactory;
import petadoption.service.HewanService;
import petadoption.service.PengajuanService;

public class AppContext {

    private static AppContext instance;

    private final HewanService hewanService;
    private final AdopterService adopterService;
    private final PengajuanService pengajuanService;

    private AppContext() {
        Repository<Hewan> hewanRepo = new InMemoryRepository<>();
        Repository<Adopter> adopterRepo = new InMemoryRepository<>();
        Repository<PengajuanAdopsi> pengajuanRepo = new InMemoryRepository<>();

        hewanService = new HewanService(hewanRepo, new HewanFactory());
        adopterService = new AdopterService(adopterRepo, pengajuanRepo);
        pengajuanService = new PengajuanService(pengajuanRepo, hewanService, adopterService);

        isiDataContoh();
    }

    public static synchronized AppContext getInstance() {
        if (instance == null) {
            instance = new AppContext();
        }
        return instance;
    }

    public HewanService getHewanService() { return hewanService; }

    public AdopterService getAdopterService() { return adopterService; }

    public PengajuanService getPengajuanService() { return pengajuanService; }

    private void isiDataContoh() {
        try {
            Hewan milo = hewanService.tambahHewan(JenisHewan.KUCING, "Milo",
                    JenisKelamin.JANTAN, "8", "3.2");
            hewanService.catatVaksin(milo.getId(), LocalDate.now().minusMonths(2));
            Hewan bruno = hewanService.tambahHewan(JenisHewan.ANJING, "Bruno",
                    JenisKelamin.JANTAN, "14", "12.5");
            Hewan coco = hewanService.tambahHewan(JenisHewan.KELINCI, "Coco",
                    JenisKelamin.BETINA, "5", "1.4");
            hewanService.tambahHewan(JenisHewan.HAMSTER, "Mochi",
                    JenisKelamin.BETINA, "3", "0.12");
            hewanService.tambahHewan(JenisHewan.BURUNG, "Kiwi",
                    JenisKelamin.JANTAN, "10", "0.3");
            hewanService.tambahHewan(JenisHewan.IKAN, "Nemo",
                    JenisKelamin.JANTAN, "6", "0.05");
            hewanService.tambahHewan(JenisHewan.ULAR, "Slinky",
                    JenisKelamin.BETINA, "20", "1.8");
            hewanService.tambahHewan(JenisHewan.KURA_KURA, "Toto",
                    JenisKelamin.JANTAN, "36", "2.0");
            hewanService.tambahCatatanMedis(bruno.getId(), LocalDate.now().minusWeeks(1),
                    "Pemeriksaan umum", "Kondisi sehat");

            Adopter andi = adopterService.tambahAdopter("3171010101900001", "Andi Pratama",
                    "081234567890", "Jl. Melati No. 5, Jakarta Selatan");
            Adopter rina = adopterService.tambahAdopter("3171020202950002", "Rina Lestari",
                    "085678901234", "Jl. Kenanga No. 12, Depok");

            PengajuanAdopsi pertama = pengajuanService.ajukan(andi.getId(), coco.getId());
            pengajuanService.setujui(pertama.getId());
            pengajuanService.ajukan(rina.getId(), bruno.getId());
        } catch (PetAdoptionException e) {
            throw new IllegalStateException("Gagal mengisi data contoh: " + e.getMessage(), e);
        }
    }
}
