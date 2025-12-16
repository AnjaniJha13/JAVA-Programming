package Anjanijava.com.challanges.Methods;

import java.util.Scanner;

public class IsNumPrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Prime Number");
        System.out.println("Please enter any number: ");
        int num = sc.nextInt();
        boolean isPrime = isPrime(num);
        if (isPrime) {
            System.out.println("True,Number is prime");
        } else {
            System.out.println("False,Number is not Prime.");
        }
    }

    public static boolean isPrime(int num) {
        int i = 2;
        while ( i < num) {
            if ( num % i == 0) {
                return false;
            }
            i++;
        }
        return true;
    }

}
