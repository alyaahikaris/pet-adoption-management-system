package petadoption.service;

public class IdGenerator {

    private final String prefix;
    private int counter;

    public IdGenerator(String prefix) {
        this.prefix = prefix;
    }

    public String lihatBerikutnya() {
        return String.format("%s%03d", prefix, counter + 1);
    }

    public void konfirmasi() {
        counter++;
    }
}
