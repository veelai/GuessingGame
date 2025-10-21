import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String correctName = "Veera";
        int guessCount = 0;

        while (true) {
        System.out.print("Guess the name (type 'quit' to exit): ");
        String guess = scanner.nextLine();
        guessCount++;

        if (guess.equalsIgnoreCase("quit")) {
                System.out.println("Game ended. You guessed " + (guessCount - 1) + " times.");
                break;
            }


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