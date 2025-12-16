package Anjanijava.com.challanges.ControlStatements.Ternary;

import java.util.Scanner;

public class StudentScore {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to number check\n");
        System.out.println("Please enter your first number: ");
        int marks = input.nextInt();

        String category = marks > 80 ? "High" : (marks > 50 ? "Moderate" : "Low");
        System.out.println("Your category  is: " + category);
    }
}
