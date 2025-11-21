import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("Choose your difficulty:");
        System.out.println("1 - Easy");
        System.out.println("2 - Medium");
        System.out.println("3 - Hard");
        int level = sc.nextInt();

        int maxRange = 0;
        int maxAttempts = 0;

        if (level == 1) {
            maxRange = 50;
            maxAttempts = 0; // unlimited
        } else if (level == 2) {
            maxRange = 100;
            maxAttempts = 10;
        } else if (level == 3) {
            maxRange = 300;
            maxAttempts = 10;
        }

        int secretNumber = rand.nextInt(maxRange) + 1;

        int attempts = 0;
        int guess = -1;

        while (guess != secretNumber) {

            // Verifica se acabou as tentativas
            if (maxAttempts > 0 && attempts >= maxAttempts) {
                System.out.println("You ran out of attempts!");
                System.out.println("The secret number was: " + secretNumber);
                return;
            }

            System.out.print("Type in your guess: ");
            guess = sc.nextInt();
            attempts++;

            if (maxAttempts > 0) {
                System.out.println("Attempts left: " + (maxAttempts - attempts));
            }

            if (guess > secretNumber) {
                System.out.println("The number you chose is greater than the secret number.");
            }

            if (guess < secretNumber) {
                System.out.println("The number you chose is less than the secret number.");
            }
        }

        System.out.println("Congratulations! You win!");
        System.out.println("The secret number is " + secretNumber);
        System.out.println("You took " + attempts + " attempts.");
    }
}
