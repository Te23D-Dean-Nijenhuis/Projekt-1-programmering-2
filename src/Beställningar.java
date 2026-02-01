import java.util.ArrayList;

public class Beställningar {
    private ArrayList<Byggnader> beställningar;

    public Beställningar() {
        beställningar = new ArrayList<>();
    }

    public void LäggTillBeställning(Byggnader e) {
        beställningar.add(e);
    }

    public void TaBortBeställning(String kund) {
        boolean found = false;
        for (Byggnader byggnader : beställningar) {
            if (kund.equals(byggnader.getKund())) {
                beställningar.remove(byggnader);
                found = true;
            }
        }
        if (!found) { // om kunden inte hittas
            System.out.println("Ingen beställning hittades för kund: " + kund);
        }

    }

    public void SkrivUtBeställning(String kund) { // skriver ut en beställning baserat på kunden
        boolean found = false;
        for (Byggnader byggnader : beställningar) {
            if (kund.equals(byggnader.getKund())) {
                System.out.println(byggnader);
                found = true;
            }
        }
        if (!found) { // om kunden inte hittas
            System.out.println("Ingen beställning hittades för kund: " + kund);
        }
    }

}