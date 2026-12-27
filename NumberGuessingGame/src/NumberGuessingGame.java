import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        int randomNumber = random.nextInt(100) + 1;
        int guess;

        System.out.println("Guess the number between 1 and 100!");

        do {
            System.out.print("Enter your guess: ");
            guess = input.nextInt();

            if (guess < randomNumber) {
                System.out.println("The number is bigger!");
            }
            else if (guess > randomNumber) {
                System.out.println("The number is smaller!");
            }
            else {
                System.out.println("Congratulations! You guessed correctly.");
            }

        } while (guess != randomNumber);

        input.close();
    }
}