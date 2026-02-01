public class Radhus extends Bostad {
    public Radhus(int pris, int yta0, int yta1, String kund, int antal, int rum, int badrum, int kök ){
        super(pris, yta0, yta1, kund, antal, rum, badrum, kök);
    }  
    
    @Override
    public String toString() {
        return "Radhus {" +
                "antal=" + antal +
                ", kund=" + kund +
                ", pris=" + pris + "SEK" +
                ", rum=" + rum +
                ", badrum=" + badrum +
                ", kök=" + kök +
                ", yta inne=" + yta0 +
                " m2, tomt=" + yta1 +
                " m2}";
    }


}
