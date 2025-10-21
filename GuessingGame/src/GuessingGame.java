import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String correctName = "Veera";

        System.out.print("Guess the name: ");
        String arvaus = scanner.nextLine();

        if (arvaus.equalsIgnoreCase(correctName)) {
            System.out.println("Correct! Congratulations!");
        } else {
            System.out.println("Wrong guess.");
        }

        scanner.close();
    }
}