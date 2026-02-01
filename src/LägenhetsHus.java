public class LägenhetsHus extends Byggnader{
    private int våningar;
    private int lägenheterPerVåning;

    public LägenhetsHus (int pris, int yta0, int yta1, String kund, int antal, int våningar, int lägenheterPerVåning){
        super(pris, yta0, yta1, kund, antal);
        this.våningar = våningar;
        this.lägenheterPerVåning = lägenheterPerVåning;
    }
    public int getVåningar() {
        return våningar;
    }
    public int getLägenheterPerVåning() {
        return lägenheterPerVåning;
    }
}
