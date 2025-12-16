package Anjanijava.com.challanges.recursion;

import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to fibonacci series\n");
        System.out.println("Please enter the number: ");
        int count = input.nextInt();
        for ( int i = 1; i <= count ; i++) {
            System.out.print(fibonacci(i) + " ");
        }

    }
    public static int fibonacci(int position) {
        System.out.print(".");
        if (position == 1) {
            return 0;
        }
        if (position == 2) {
            return 1;
        }
        return fibonacci(position -1) + fibonacci(position - 2);

    }

}
