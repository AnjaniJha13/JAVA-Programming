package Anjanijava.com.challanges.bitwise;

import java.util.Scanner;

public class bitwsieOR {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Showcasing Bitwise AND operator\n");
        System.out.println("Please enter the first number:");
        int first = sc.nextInt();
        System.out.println("Now,Enter the other number:");
        int second = sc.nextInt();

        int result = first | second;
        System.out.println("Result is :" + result);
    }

}
