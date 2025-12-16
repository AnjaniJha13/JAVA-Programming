package Anjanijava.com.Mathclass;

import java.util.Scanner;

public class GuessingGame {

    int random;

    GuessingGame() {
        random = (int) Math.ceil(Math.random() * 100);
    }

    /**
     * guessno.
     * (-) Negative if no. is smaller
     * (+) Positive if no. is bigger
     * (=) Equal if the no. is guessed correctly
     */

    int guess(int guessNumber) {
        return guessNumber - random;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        GuessingGame game = new GuessingGame();
        System.out.println("Welcome to the guessing game.Guess the number 0 and 100");
        int guess;
        int result;

        do {
            System.out.println("Guess the number: ");
            guess = input.nextInt();
            result = game.guess(guess);
            if (result ==0) {
                System.out.println("Congrats , your guess is correct");
            } else if(result < 0){
                System.out.println("Please guess higher");
            } else {
                System.out.println("Please guess lower");
            }
        }while(result != 0);
    }
}
