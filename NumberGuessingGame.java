import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		Random rand = new Random();

		int secretNum = rand.nextInt(101);
		int offsetPlus = rand.nextInt(101);
		int top = secretNum + offsetPlus;
		int bottom = 0;
		while (top >= 100) {
			offsetPlus = rand.nextInt(101);
			top = secretNum + offsetPlus;
		}
		System.out.println("Welcome to the number guessing game!");
		System.out.println("I am thinking of a number between " + bottom + " and " + top);
		System.out.println("Start by guessing a number!");

		int userInput = input.nextInt();

		while (userInput > secretNum || userInput < secretNum) {
			if (userInput > secretNum) {
				System.out.println("Guess lower");
				userInput = input.nextInt();
			} else if (userInput < secretNum) {
				System.out.println("Guess Higher");
				userInput = input.nextInt();
			}
		}
		if (userInput == secretNum) {
			System.out.println("Correct!");

		}
		input.close();
	}
}
