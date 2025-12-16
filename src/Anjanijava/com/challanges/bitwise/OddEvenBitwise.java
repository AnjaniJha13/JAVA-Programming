package Anjanijava.com.challanges.bitwise;

import java.util.Scanner;

public class OddEvenBitwise {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Showcasing Bitwise EVEN or ODD Number\n");
            System.out.println("Please enter a number:");
            int num = sc.nextInt();
            if ((num & 1) == 1) {
                System.out.println("It is an odd number");
            } else {
                System.out.println("It is an even number");
            }
        }
}

