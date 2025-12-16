package Anjanijava.com.challanges.ControlStatements.Ternary;

import java.util.Scanner;
//Absolute num => [ -87 = 87 ] , [87 = 87]

public class AbsoluteNum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to number check\n");
        System.out.println("Please enter your first number: ");
        int num = input.nextInt();

        int result = num >= 0 ? num : -num;
        System.out.println("Absoulte number is: " + result);


    }

}
