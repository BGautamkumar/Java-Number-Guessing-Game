
import java.util.Scanner;
import java.util.Random;

public class NumberGuessingForEachLoop {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Welcome to the Number Guessing Game!");

        System.out.print("Enter the minimum number: ");
        int min = scanner.nextInt();

        System.out.print("Enter the maximum number: ");
        int max = scanner.nextInt();

        if (min > max) {
            System.out.println("Invalid number range!");
            scanner.close();
            return;
        }

        int randomNumber = random.nextInt(min, max + 1);
        boolean isGuessed = false;

        int[] attempts = {1, 2, 3};

        System.out.println("You have 3 chances to guess the number!");

        for (int attempt : attempts) {

            System.out.print("Attempt " + attempt + ": ");
            int guess = scanner.nextInt();

            if (guess == randomNumber) {
                System.out.println("Congratulations! Are you Psychic?");
                isGuessed = true;
                break;
            } else {
                System.out.println("Incorrect guess!");
            }
        }

        if (!isGuessed) {
            System.out.println("Better luck next time!");
            System.out.println("The correct number was: " + randomNumber);
        }

        scanner.close();
    }
}
