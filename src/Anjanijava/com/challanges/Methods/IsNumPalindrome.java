package Anjanijava.com.challanges.Methods;

import java.util.Scanner;

public class IsNumPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Palindrome");
        System.out.println("Please enter any number: ");
        int num = sc.nextInt();
        boolean isPalindrome = isPalindrome(num);
        if (isPalindrome) {
            System.out.println("Your num is Palindrome number");
        } else {
            System.out.println("Your num is not Palindrome number");
        }
    }

    public static boolean isPalindrome(int num) {
        return num == reverse(num);
    }


    public static int reverse(int num) {
        int newNum = 0;
        while (num > 0) {
            int digit = num % 10;
            newNum = newNum * 10 + digit;
            num /= 10;
        }
        return newNum;
    }

}