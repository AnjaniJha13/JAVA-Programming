package Anjanijava.com.challanges.Dowhile;

import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num = 3,guess;
        System.out.println("Welcome to the number guessing game");
        do {
            System.out.println("Please guess the number between 0 and 10: ");
            guess = input.nextInt();
        }while(num != guess);
        System.out.println("You have successfuly guessed the number");
    }
}
