import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        int val = 0;
        Scanner keyboard = new Scanner(System.in); // scanner som kan läsa användar input från konsolen
        Meny();
        val = Val(5, keyboard); // val metod med 5 val.

        switch (val) { // en switch baserat på val;
            case 1:
                    System.out.println("Vad vill du göra för beställning?");
                    System.out.println("1. Villa");
                    System.out.println("2. Radhus");
                    System.out.println("3. Lägenhetshus");
                    System.out.println("4. Garage");
                    val = Val(4, keyboard); // val med 4 alternati

                    break;

            case 2:

                break;

            case 3:

                break;

            case 4:

                break;

            case 5:

                break;
            default:
                break;
        }

    }

    public static int Val(int antalVal, Scanner keyboard) { // dyanamisk val metod där det går att besämma antalet val;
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

        return val;
    }

    public static void Meny() { // en metod som skriver ut Val menyn.
        System.out.println("Meny: ");
        System.out.println("1. Lägg till en beställning.");
        System.out.println("2. ändra en beställning.");
        System.out.println("3. ta bort en beställning");
        System.out.println("4. Skriv ut en beställning");
        System.out.println("5. Avluta programmet");
        System.out.println("Skriv 1 - 5. Tryck sedan enter för att välja");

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
