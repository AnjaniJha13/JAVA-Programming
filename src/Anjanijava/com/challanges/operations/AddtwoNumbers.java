package Anjanijava.com.challanges.operations;

import java.util.Scanner;

public class AddtwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number1:");
        int num1 = sc.nextInt();
        System.out.println("Enter a number2:");
        int num2 = sc.nextInt();
        System.out.println("Add two numbers:");
        int Sum = num1  +  num2;
        System.out.println(Sum);

    }
}
