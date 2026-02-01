public class Bostad extends Byggnader {
    protected int rum;
    protected int badrum;
    protected int kök;

    public Bostad(int pris, int yta0, int yta1, String kund, int antal, int rum, int badrum, int kök){
        super(pris, yta0, yta1, kund, antal);
        this.rum = rum;
        this.badrum = badrum;
        this.kök = kök;
    }
    
    public int getBadrum() {
        return badrum;
    }
    public int getKök() {
        return kök;
    }
    public int getRum() {
        return rum;
    }
}
