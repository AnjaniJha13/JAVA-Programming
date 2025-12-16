package Anjanijava.com.challanges.ControlStatements.Ternary;

import java.util.Scanner;

public class EvenOrOdd {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            System.out.println("Welcome to number check\n");
            System.out.println("Please enter your first number: ");
            int num = input.nextInt();

            String result= num%2 == 0? "Even" : "Odd";
            System.out.println("Your number is " + result);
        }
}
