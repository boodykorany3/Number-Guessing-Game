import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        final int min = 1;
        final int max = 100;
        final int maxAttempts = 5;

        Scanner scanner = new Scanner(System.in);
        NumberGuessingGame game = new NumberGuessingGame(min, max, maxAttempts, scanner);
        game.play();

        scanner.close();
    }
}
