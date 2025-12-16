package Anjanijava.com.Operators;

import java.util.Scanner;

public class Relational {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to driving license portal");
        System.out.println("Please enter your age:");
        int age = input.nextInt();

        if (age >= 18) {
            System.out.println("You are eligible to driving");
        } else {
            System.out.println("You are not eligible");
        }
    }
}
