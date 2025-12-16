package Anjanijava.com.challanges.bitwise;
import java.util.Scanner;
//compliment NOT
public class bitwiseNOT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Showcasing Bitwise AND operator\n");
        System.out.println("Please enter the first number:");
        int first = sc.nextInt();

        int result = ~(first);
        System.out.println("Result is :" + result);
    }
}

