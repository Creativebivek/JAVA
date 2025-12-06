public class hi {
	public static void main(String[] args) {
		java.util.Scanner scanner = new java.util.Scanner(System.in);
		java.util.Random rand = new java.util.Random();

		System.out.println("Welcome to the Number Guessing Game!");

		boolean playAgain = true;
		while (playAgain) {
			int target = rand.nextInt(100) + 1; // 1..100
			int attempts = 0;

			System.out.println("I have chosen a number between 1 and 100. Try to guess it.");

			while (true) {
				System.out.print("Enter your guess: ");
				String line = scanner.nextLine();
				int guess;
				try {
					guess = Integer.parseInt(line.trim());
				} catch (NumberFormatException e) {
					System.out.println("Please enter a valid integer.");
					continue;
				}

				attempts++;
				if (guess < target) {
					System.out.println("Too low.");
				} else if (guess > target) {
					System.out.println("Too high.");
				} else {
					System.out.println("Correct! You guessed it in " + attempts + " attempts.");
					break;
				}
			}

			System.out.print("Play again? (y/n): ");
			String resp = scanner.nextLine().trim().toLowerCase();
			playAgain = resp.startsWith("y");
		}

		System.out.println("Thanks for playing!");
		scanner.close();
	}
}
