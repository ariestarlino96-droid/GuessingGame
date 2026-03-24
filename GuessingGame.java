import java.util.Random;
import java.util.Scanner;

public class GuessingGame {

    Scanner sc = new Scanner(System.in);
    Random rand = new Random();

    String playerName;
    int secretNumber;
    int attempts;
    final int MAX_ATTEMPTS = 10;

    // displayWelcome()
    void displayWelcome() {
        System.out.println("========================================");
        System.out.println("    WELCOME TO THE GUESSING GAME!");
        System.out.println("========================================");
        System.out.println("Hello, " + playerName + "!\n");
        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("You have 10 attempts to guess it.");
        System.out.println("I'll give you a hint after each guess.\n");
        System.out.println("Let's begin!");
        System.out.println("========================================");
    }

    // generateSecretNumber()
    int generateSecretNumber(int min, int max) {
        return rand.nextInt(max - min + 1) + min;
    }

    // getUserGuess()
    int getUserGuess() {
        int guess;
        while (true) {
            System.out.print("Enter your guess (1-100): ");
            guess = sc.nextInt();

            if (guess >= 1 && guess <= 100) {
                return guess;
            } else {
                System.out.println("Invalid! Please enter a number between 1 and 100.");
            }
        }
    }

    // giveHint()
    void giveHint(int guess) {
        if (guess < secretNumber) {
            System.out.println("Too low! Try a higher number.");
        } else if (guess > secretNumber) {
            System.out.println("Too high! Try a lower number.");
        }
    }

    // playGame()
    void playGame() {
        attempts = 0;

        while (attempts < MAX_ATTEMPTS) {
            attempts++;
            System.out.println("\n--- Attempt #" + attempts + " ---");

            int guess = getUserGuess();

            if (guess == secretNumber) {
                System.out.println("\nCongratulations " + playerName + "!");
                System.out.println("You guessed the number " + secretNumber + " in " + attempts + " attempts!");
                return;
            } else {
                giveHint(guess);
            }
        }

        // if failed
        System.out.println("\nGAME OVER!");
        System.out.println("You've used all 10 attempts.");
        System.out.println("The secret number was " + secretNumber + ".");
        System.out.println("Better luck next time, " + playerName + "!");
    }

    // displayStats()
    void displayStats() {
        String rating;

        if (attempts == 1) {
            rating = "Perfect!";
        } else if (attempts <= 3) {
            rating = "Excellent!";
        } else if (attempts <= 6) {
            rating = "Good job!";
        } else if (attempts <= 10) {
            rating = "Nice try!";
        } else {
            rating = "Better luck next time!";
        }

        System.out.println("\n========================================");
        System.out.println("            GAME STATISTICS");
        System.out.println("========================================");
        System.out.println("Player: " + playerName);
        System.out.println("Secret Number: " + secretNumber);
        System.out.println("Attempts Used: " + attempts);
        System.out.println("Rating: " + rating);
        System.out.println("========================================");
    }

    // askPlayAgain()
    boolean askPlayAgain() {
        System.out.print("\nWould you like to play again, " + playerName + "? (Y/N): ");
        char choice = sc.next().toLowerCase().charAt(0);
        return choice == 'y';
    }

    // startGame()
    void startGame() {
        System.out.println("========================================");
        System.out.println("    WELCOME TO THE GUESSING GAME!");
        System.out.println("========================================");
        System.out.print("Enter your name: ");
        playerName = sc.nextLine();

        boolean playAgain;

        do {
            secretNumber = generateSecretNumber(1, 100);
            displayWelcome();
            playGame();
            displayStats();
            playAgain = askPlayAgain();
        } while (playAgain);

        System.out.println("\n========================================");
        System.out.println("Thanks for playing, " + playerName + "!");
        System.out.println("See you next time!");
        System.out.println("========================================");
    }

    public static void main(String[] args) {
        GuessingGame game = new GuessingGame();
        game.startGame();
    }
}