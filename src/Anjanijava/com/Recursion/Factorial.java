package Anjanijava.com.Recursion;
import java.sql.SQLOutput;
import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Factorial generator\n");
        System.out.println("Please enter your number: ");
        int num = input.nextInt();
        long fact = factorial(num);
        System.out.println("Factorial of your number is: " + fact);
    }

    public static long factorial(int num) {
        if (num == 1) {
            return 1;
        }else {
            return num * factorial(num - 1);
        }
    }


    public static long factorialIterative(int num) {
        long result = 1;
        for (int i = 1; i <= num ; i++) {
            result *= i;
        }
        return result;
    }
}
