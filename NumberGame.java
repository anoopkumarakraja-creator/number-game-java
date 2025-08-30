/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/

import java.util.Random;
import java.util.Scanner;

public class NumberGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int roundsPlayed = 0;
        int totalScore = 0;
        boolean playAgain = true;

        System.out.println(" Welcome to the Number Guessing Game!");

        while (playAgain) {
            int numberToGuess = rand.nextInt(100) + 1; 
            int attempts = 0;
            int maxAttempts = 5;
            roundsPlayed++;

            System.out.println("\nRound " + roundsPlayed + ": Guess the number between 1 and 100!");

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                
                if (!sc.hasNextInt()) {
                    System.out.println(" Invalid input! Please enter a number.");
                    sc.next(); 
                    continue;
                }
                
                int guess = sc.nextInt();
                attempts++;

                if (guess == numberToGuess) {
                    System.out.println(" Correct! You guessed it in " + attempts + " attempts.");
                    int score = maxAttempts - attempts + 1; 
                    totalScore += score;
                    break;
                } else if (guess < numberToGuess) {
                    System.out.println("Too low! Try again.");
                } else {
                    System.out.println("Too high! Try again.");
                }
            }

            if (attempts == maxAttempts) {
                System.out.println(" Out of attempts! The number was: " + numberToGuess);
            }

            System.out.println("Your current score: " + totalScore);

            System.out.print("Do you want to play another round? (yes/no): ");
            String response = sc.next().toLowerCase();
            playAgain = response.equals("yes");
        }

        System.out.println("\n Game Over! You played " + roundsPlayed + " rounds with a total score of " + totalScore + ".");
        sc.close();
    }
}
