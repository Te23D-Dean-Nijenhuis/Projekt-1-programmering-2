public class Garage extends Byggnader {
    private int bilar;

    public Garage(int pris, int yta0, int yta1, String kund, int antal, int bilar) {
        super(pris, yta0, yta1, kund, antal);
        this.bilar = bilar;
    }

    public int getBilar() {
        return bilar;
    }

    
    @Override
    public String toString() {
        return "Lägenhetshus {" +
                "antal=" + antal +
                ", kund=" + kund +
                ", pris=" + pris + "SEK" +
                ", kapacitet (bilar)=" + bilar +
                ", yta per bil=" + yta0 +
                " m2, annan yta=" + yta1 +
                " m2}";
    }
}
