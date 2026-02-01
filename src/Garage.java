public class Garage extends Byggnader {
    private int bilar;

    public Garage(int pris, int yta0, int yta1, String kund, int antal, int bilar) {
        super(pris, yta0, yta1, kund, antal);
        this.bilar = bilar;
    }

    public int getBilar() {
        return bilar;
    }
}
