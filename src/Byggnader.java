public class Byggnader {
    protected int pris;

    protected int yta0; // yta 0 till exempel inne
    protected int yta1; // yta 1 till exempel utomhus

    protected String kund;
    protected int antal;

    public Byggnader(int pris, int yta0, int yta1, String kund, int antal) {
        this.pris = pris;
        this.yta0 = yta0;
        this.yta1 = yta1;
        this.kund = kund;
        this.antal = antal;
    }

    public String getKund() {
        return kund;
    }
    public int getPris() {
        return pris;
    }
    public int getYta0() {
        return yta0;
    }
    public int getYta1() {
        return yta1;
    }

}
