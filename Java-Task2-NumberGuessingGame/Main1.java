import java.util.Random;
import java.util.Scanner;

public class Main1 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        char playAgain;

        do {

            System.out.println("=================================");
            System.out.println(" Welcome to Number Guessing Game ");
            System.out.println("=================================");

            Random random = new Random();
            int secretNumber = random.nextInt(100) + 1;

            int attempts = 0;
            int maxAttempts = 7;
            int userGuess = 0;

            while (attempts < maxAttempts) {

                System.out.print("Enter your guess (1-100): ");
                userGuess = scanner.nextInt();

                attempts++;

                if (userGuess == secretNumber) {
                    System.out.println(" Congratulations! You guessed the correct number.");
                    break;
                } 
                else if (userGuess < secretNumber) {
                    System.out.println(" Too Low! Try again.");
                } 
                else {
                    System.out.println(" Too High! Try again.");
                }

                System.out.println("Attempts Left: " + (maxAttempts - attempts));
            }

            if (userGuess != secretNumber) {
                System.out.println("\n Game Over!");
                System.out.println("The correct number was: " + secretNumber);
            }

            System.out.print("\nDo you want to play again? (Y/N): ");
            playAgain = scanner.next().charAt(0);

            System.out.println();

        } while (playAgain == 'Y' || playAgain == 'y');

        System.out.println("=================================");
        System.out.println("Thank you for playing!");
        System.out.println("Have a nice day ");
        System.out.println("=================================");

        scanner.close();
    }
}