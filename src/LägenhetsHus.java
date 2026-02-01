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

    @Override
    public String toString() {
        return "Lägenhetshus {" +
                "antal=" + antal +
                ", kund=" + kund +
                ", pris=" + pris + "SEK" +
                ", våningar=" + våningar +
                ", lägenheter per våning" + lägenheterPerVåning +
                ", yta per lägenhet inne=" + yta0 +
                " m2, tomt för hela byggnaden=" + yta1 +
                " m2}";
    }


}
