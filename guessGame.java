package gfg;

import java.util.Scanner;

public class guessGame {
    public static void guessNumberGame() {
        Scanner sc = new Scanner(System.in);

        // Generates a number between 1 and 100 inclusive
        int number = (int) (Math.random() * 100) + 1;
        int k = 5;
        boolean isCorrect = false;

        System.out.println("I have chosen a number between 1 and 100. You have " + k + " tries!");

        for (int i = 0; i < k; i++) {
            System.out.println("\nAttempt " + (i + 1) + "/" + k + " - Enter your guess:");

            // Check if input is an integer
            if (!sc.hasNextInt()) {
                System.out.println("Invalid entry! Please enter a whole number.");
                sc.next(); // Clear the invalid input
                i--;       // Do not consume a trial for an invalid attempt
                continue;
            }

            int guess = sc.nextInt();

            if (guess > number) {
                System.out.println("The guessed number is higher than the actual number.");
            } else if (guess < number) {
                System.out.println("The guessed number is lower than the actual number.");
            } else {
                System.out.println("🎉 Correct guess! You won!");
                isCorrect = true;
                break; // Stop loop when correct
            }
        }

        if (!isCorrect) {
            System.out.println("\nYou ran out of attempts! The correct number was: " + number);
        }

        sc.close();
    }

    public static void main(String[] args) {
        guessNumberGame();
    }
}
