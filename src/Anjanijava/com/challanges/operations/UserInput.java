package Anjanijava.com.challanges.operations;

import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) {
        System.out.println("Please enter your name: ");
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        System.out.println("Welcome " + name + " to KG Coding");

    }
}
