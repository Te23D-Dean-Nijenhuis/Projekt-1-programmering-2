import java.util.ArrayList;

public class Beställningar {
    private ArrayList<Byggnader> beställningar;

    public Beställningar(){
        beställningar = new ArrayList<>();
    }

    public void LäggTillBeställning(Byggnader e){
        beställningar.add(e);
    }

    public void TaBortBeställning(String namn){
        for (Byggnader byggnader : beställningar) {
            
        }
    }

    
}