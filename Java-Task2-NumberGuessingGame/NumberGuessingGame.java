
import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int score = 0;
        String playAgain;

        System.out.println("================================");
        System.out.println("       NUMBER GUESSING GAME");
        System.out.println("================================");

        do {

            int secretNumber = random.nextInt(100) + 1;
            int attempts = 0;
            int maxAttempts = 7;
            boolean won = false;

            System.out.println("\nGuess a number between 1 and 100.");
            System.out.println("You have 7 attempts.");

            while (attempts < maxAttempts) {

                System.out.print("\nEnter your guess: ");
                int guess = sc.nextInt();

                attempts++;

                if (guess == secretNumber) {
                    System.out.println("Correct! You won!");
                    System.out.println("Attempts used: " + attempts);

                    score++;
                    won = true;
                    break;
                }
                else if (guess < secretNumber) {
                    System.out.println("Too Low! Try a higher number.");
                }
                else {
                    System.out.println("Too High! Try a lower number.");
                }

                System.out.println("Attempts remaining: "
                        + (maxAttempts - attempts));
            }

            if (!won) {
                System.out.println("\nGame Over!");
                System.out.println("The correct number was: "
                        + secretNumber);
            }

            System.out.println("Your total score: " + score);

            System.out.print("\nDo you want to play again? (yes/no): ");
            playAgain = sc.next();

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("\n================================");
        System.out.println("       THANK YOU FOR PLAYING!");
        System.out.println("       Final Score: " + score);
        System.out.println("================================");

        sc.close();
    }
}
