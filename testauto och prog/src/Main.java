import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        morsetranslator translator = new morsetranslator();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Morse-översättare");
        System.out.println("1. Engelska -> Morse");
        System.out.println("2. Morse -> Engelska");
        System.out.print("Välj alternativ (1 eller 2): ");

        String choiceInput = scanner.nextLine().trim();

        if (!choiceInput.matches("[12]")) {
            System.out.println("Fel: Du måste välja 1 eller 2.");
            return;
        }

        int choice = Integer.parseInt(choiceInput);

        try {
            if (choice == 1) {
                System.out.print("Skriv engelsk text (A-Z, mellanslag tillåtet): ");
                String text = scanner.nextLine();
                String morse = translator.toMorse(text);
                System.out.println("Morse: " + morse);
            } else {
                System.out.print("Skriv morsekod (punkt och streck, separera bokstäver med mellanslag): ");
                String morse = scanner.nextLine();
                String english = translator.toEnglish(morse);
                System.out.println("Engelska: " + english);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Fel vid översättning: " + e.getMessage());
        }
    }
}