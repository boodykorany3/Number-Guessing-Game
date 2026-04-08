import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    private final int min;
    private final int max;
    private final int maxAttempts;
    private final Scanner scanner;
    private final Random random;

    public NumberGuessingGame(int min, int max, int maxAttempts, Scanner scanner) {
        this.min = min;
        this.max = max;
        this.maxAttempts = maxAttempts;
        this.scanner = scanner;
        this.random = new Random();
    }

    // Main game loop.
    public void play() {
        int targetNumber = random.nextInt(max - min + 1) + min;
        int attemptsUsed = 0;
        boolean guessedCorrectly = false;

        System.out.println("Guess the number between " + min + " and " + max + ".");
        System.out.println("You have " + maxAttempts + " attempts.");

        while (attemptsUsed < maxAttempts && !guessedCorrectly) {
            Integer guess = readGuess();
            if (guess == null) {
                continue;
            }

            if (guess < min || guess > max) {
                System.out.println("Please enter a number between " + min + " and " + max + ".");
                continue;
            }

            attemptsUsed++;
            guessedCorrectly = handleGuess(guess, targetNumber);
        }

        if (!guessedCorrectly) {
            System.out.println("Game over! The number was " + targetNumber + ".");
        }
    }

    // Reads one guess from user and handles non-numeric input.
    private Integer readGuess() {
        System.out.print("Enter your guess: ");

        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a valid number.");
            scanner.next();
            return null;
        }

        return scanner.nextInt();
    }

    // Prints feedback and returns true only for the correct guess.
    private boolean handleGuess(int guess, int targetNumber) {
        if (guess > targetNumber) {
            System.out.println("Too high");
            return false;
        }

        if (guess < targetNumber) {
            System.out.println("Too low");
            return false;
        }

        System.out.println("Correct!");
        return true;
    }
}
