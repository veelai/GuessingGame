import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String correctName = "Veera";
        int guessCount = 0;

        while (true) {
        System.out.print("Guess the name: ");
        String guess = scanner.nextLine();
        guessCount++;

        if (guess.equalsIgnoreCase(correctName)) {
            System.out.println("Correct! Congratulations!");
            System.out.println("You guessed " + guessCount + " times.");
            break;
        } else {
            System.out.println("Wrong guess.");
        }
        }

        scanner.close();
    }
}