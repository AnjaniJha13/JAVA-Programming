package Anjanijava.com.challanges.ForLoop;
import java.util.Scanner;

public class PrimeNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Find Prime Numbers");
        System.out.println("Enter any number: ");
        int num = input.nextInt();
        boolean isPrime = isPrime(num);
        System.out.println("Your number is " + (isPrime ? "Prime" : "Not Prime"));

    }

    public static boolean isPrime(int num) {
        for (int i = 2; i < num ; i++) {
            if (num % i == 0) {
                return false;
            }

        }
        return true;
    }
}