import java.util.ArrayList;

public class Beställningar {
    private ArrayList<Byggnad> beställningar;

    public Beställningar(){
        beställningar = new ArrayList<>();
    }

    public void LäggTillBeställning(Byggnad e){
        beställningar.add(e);
    }

    public void TaBortBeställning(String namn){
        for (Byggnad byggnad : beställningar) {
            
        }
    }

    
}