import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		Random newNum = new Random();
		int guessNum = newNum.nextInt(100);
		System.out.println("Guess a number");
		int userGuess = input.nextInt();
		while (userGuess != guessNum) {
			String guess = null;
			if (userGuess > guessNum) {
				guess = "Guess lower!";
				System.out.println(guess);
				userGuess = input.nextInt();
			} else if (userGuess < guessNum) {
				guess = "Guess higher!";
				System.out.println(guess);
				userGuess = input.nextInt();
			}
		}
		System.out.println("Correct!");
		input.close();
	}
}
