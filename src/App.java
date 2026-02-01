import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        int val = 0;
        Beställningar beställningar = new Beställningar();

        Scanner keyboard = new Scanner(System.in); // scanner som kan läsa användar input från konsolen

        while (val != 4) {

            Meny();
            val = Val(4, keyboard); // val metod med 5 val.

            switch (val) { // en switch baserat på val;
                case 1: {

                    System.out.println("Vad vill du göra för beställning?");
                    System.out.println("1. Villa");
                    System.out.println("2. Radhus");
                    System.out.println("3. Lägenhetshus");
                    System.out.println("4. Garage");
                    val = Val(4, keyboard); // val med 4 alternati

                    switch (val) {
                        case 1: { // villa
                            System.out.print("Hur stor yta vill du ha inomhus? (m^2): ");
                            int yta0 = readint(keyboard);

                            System.out.print("Hur stor yta vill du ha som tomt? (m^2): ");
                            int yta1 = readint(keyboard);

                            System.out.print("Hur vill du bli identifierad (kund): ");
                            String kund = readString(keyboard);

                            System.out.print("Hur många rum vill du ha? (exkl. badrum och kök): ");
                            int rum = readint(keyboard);

                            System.out.print("Hur många badrum vill du ha?: ");
                            int badrum = readint(keyboard);

                            System.out.print("Hur många kök vill du ha?: ");
                            int kök = readint(keyboard);

                            System.out.print("Hur många villor vill du beställa?: ");
                            int antal = readint(keyboard);

                            int pris = antal * (yta0 * 40000 + yta1 * 2000);

                            Villa e = new Villa(pris, yta0, yta1, kund, antal, rum, badrum, kök);
                            beställningar.LäggTillBeställning(e);
                            break;
                        }
                        case 2: { // radhus
                            System.out.print("Hur stor yta vill du ha inomhus? (m^2): ");
                            int yta0 = readint(keyboard);

                            System.out.print("Hur stor yta vill du ha som tomt? (m^2): ");
                            int yta1 = readint(keyboard);

                            System.out.print("Hur vill du bli identifierad (kund): ");
                            String kund = readString(keyboard);

                            System.out.print("Hur många rum?: ");
                            int rum = readint(keyboard);

                            System.out.print("Hur många badrum?: ");
                            int badrum = readint(keyboard);

                            System.out.print("Hur många kök?: ");
                            int kök = readint(keyboard);

                            System.out.print("Hur många radhus vill du beställa?: ");
                            int antal = readint(keyboard);

                            int pris = antal * (yta0 * 35000 + yta1 * 1500);

                            Radhus e = new Radhus(pris, yta0, yta1, kund, antal, rum, badrum, kök);
                            beställningar.LäggTillBeställning(e);
                            break;
                        }
                        case 3: { // lägenhets hus
                            System.out.print("Hur stor yta per lägenhet? (m^2): ");
                            int yta0 = readint(keyboard);

                            System.out.print("Hur stor tomtyta? (m^2): ");
                            int yta1 = readint(keyboard);

                            System.out.print("Hur vill du bli identifierad (kund): ");
                            String kund = readString(keyboard);

                            System.out.print("Hur många våningar?: ");
                            int våningar = readint(keyboard);

                            System.out.print("Hur många lägenheter per våning?: ");
                            int lägenheterPerVåning = readint(keyboard);

                            System.out.print("Hur många lägenhetshus vill du beställa?: ");
                            int antal = readint(keyboard);

                            int pris = antal * våningar * lägenheterPerVåning * (yta0 * 30000);

                            LägenhetsHus e = new LägenhetsHus(
                                    pris, yta0, yta1, kund, antal, våningar, lägenheterPerVåning);
                            beställningar.LäggTillBeställning(e);
                            break;
                        }

                        case 4: { // garage
                            val = 0;
                            System.out.print("Hur stor yta per bil? (m^2): ");
                            int yta0 = readint(keyboard);

                            System.out.print("Hur stor övrig yta? (m^2): ");
                            int yta1 = readint(keyboard);

                            System.out.print("Hur vill du bli identifierad (kund): ");
                            String kund = readString(keyboard);

                            System.out.print("Hur många bilar ska garaget rymma?: ");
                            int bilar = readint(keyboard);

                            System.out.print("Hur många garage vill du beställa?: ");
                            int antal = readint(keyboard);

                            int pris = antal * (bilar * yta0 * 12000 + yta1 * 2000);

                            Garage e = new Garage(pris, yta0, yta1, kund, antal, bilar);
                            beställningar.LäggTillBeställning(e);
                            break;
                        }
                    }
                    break;
                }

                case 2: {
                     // ta bort en beställning baserat på kund
                    System.out.println("Vad är din identifikator?: du tar bort");
                    String kund = readString(keyboard);
                    beställningar.TaBortBeställning(kund);

                    break;

                }
                case 3: {// skriv ut beställning baserat på kund
                    System.out.println("Vad är din identifikator?: du skriver ut");
                    String kund = readString(keyboard);
                    beställningar.SkrivUtBeställning(kund);

                    break;

                }
                case 4: {

                    break;
                }
                default:
                    break;
            }
        }

    }

    public static int Val(int antalVal, Scanner keyboard) throws InterruptedException { // dyanamisk val metod där det
        // går att besämma antalet val;
        boolean success = false;
        int val = 0;
        while (!success) {
            val = readint(keyboard);
            if (val > 0 && val <= antalVal) {
                success = true;
            } else {
                System.out.println("ange ett tal mellan 1 och " + antalVal);
            }
        }
        Thread.sleep(1000);

        return val;
    }

    public static void Meny() { // en metod som skriver ut Val menyn.
        System.out.println("Meny: ");
        System.out.println("1. Lägg till en beställning.");
        System.out.println("2. ta bort en beställning");
        System.out.println("3. Skriv ut en beställning");
        System.out.println("4. Avluta programmet");
        System.out.println("Skriv 1 - 4. Tryck sedan enter för att välja");

    }

    public static int readint(Scanner keyboard) { // gör som namnet heter
        int temp = 0;
        boolean success = false;
        while (!success) {
            try {
                temp = keyboard.nextInt();
                success = true;
            } catch (Exception e) {
                System.out.println("DET KAN INTE VARA EN STRING DUMBO!!");
                success = false;
                keyboard.nextLine();
            }
        }
        keyboard.nextLine();
        return temp;

    }

    public static String readString(Scanner keyboard) { // gör som namnet heter
        String temp = "sfjsifj"; // blev ibland problem när stringen var nullad

        temp = keyboard.next();
        return temp;
    }
}
