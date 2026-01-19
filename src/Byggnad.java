public class Byggnad {
    protected int pris;

    protected int yta0; // yta 0 till exempel inne
    protected int yta1; // yta 1 till exempel utomhus

    protected String kund;

    Byggnad(int pris, int yta0, int yta1) {
        this.pris = pris;
        this.yta0 = yta0;
    }
}
