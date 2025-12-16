package Anjanijava.com.challanges.Ifelse;

import java.util.Scanner;

public class DetermineNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = input.nextInt();
        if (num < 0){
            System.out.println("It is a negative number");
        }else if ( num > 0) {
            System.out.println("It is a positive number");
        }else {
            System.out.println("It is  zero");
        }
    }
}
