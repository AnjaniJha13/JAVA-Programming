package Anjanijava.com.challanges.Methods;

import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Armstrong number");
        System.out.println("Please enter any number: ");
        int num = input.nextInt();
        boolean isArmstrong = isArmstrong(num);
        if (isArmstrong) {
            System.out.println("Your num is Armstrong");
        } else {
            System.out.println("Your num is not Armstrong");
        }
    }

    public static boolean isArmstrong(int num) {
        int noOfDigits = noOfDigits(num);
        int numCopy = num;
        System.out.println("No of Digits:" + noOfDigits);
        int finalNumber = 0;
        while (num > 0) {
            int lastdigit = num % 10;
            num /= 10;
            finalNumber += pow(lastdigit,noOfDigits);

        }
        return finalNumber == numCopy;
    }

 //num1 : number/integer ; num2 is the power
    public static int pow(int num1 , int num2) {
        int result = num1;
        int i = 0;
        while ( i < num2) {
            result *= num1;
            i++;
        }
        return result;
    }

    public static int noOfDigits(int num) {
        int digits = 0;
        while (num > 0) {
            digits++;
            num /= 10;
        }
        return digits;

    }
}
