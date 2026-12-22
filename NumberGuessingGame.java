
import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int round = 1;
        int totalWins = 0;

        System.out.println("================================");
        System.out.println("     NUMBER GUESSING GAME");
        System.out.println("================================");

        String playAgain = "yes";

        while (playAgain.equalsIgnoreCase("yes")) {

            int secretNumber = random.nextInt(100) + 1;
            int attempts = 0;
            int maxAttempts = 7;
            boolean guessedCorrectly = false;

            System.out.println("\nRound " + round);
            System.out.println("Guess a number between 1 and 100.");
            System.out.println("You have 7 attempts.");

            while (attempts < maxAttempts) {

                System.out.print("\nEnter your guess: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Please enter a valid number.");
                    sc.next();
                    continue;
                }

                int guess = sc.nextInt();
                attempts++;

                System.out.println("Attempt: " + attempts
                        + "/" + maxAttempts);

                if (guess < 1 || guess > 100) {
                    System.out.println("Enter a number between 1 and 100.");
                } else if (guess > secretNumber) {
                    System.out.println("Too High!");
                } else if (guess < secretNumber) {
                    System.out.println("Too Low!");
                } else {
                    System.out.println("Correct! You Won!");
                    System.out.println("You guessed it in "
                            + attempts + " attempts.");
                    guessedCorrectly = true;
                    totalWins++;
                    break;
                }
            }

            if (!guessedCorrectly) {
                System.out.println("\nYou Lost!");
                System.out.println("The correct number was: "
                        + secretNumber);
            }

            System.out.println("\nRound " + round
                    + " - Attempts used: " + attempts);

            System.out.println("Total rounds won: " + totalWins);

            System.out.print("\nDo you want to play again? (yes/no): ");
            playAgain = sc.next();

            round++;
        }

        System.out.println("\n================================");
        System.out.println("       THANK YOU FOR PLAYING");
        System.out.println("================================");

        sc.close();
    }
}
