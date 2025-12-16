package Anjanijava.com.challanges.Ifelse;
import java.util.Scanner;

public class GreatestofAllthree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of a:");
        System.out.println("Enter the value of b:");
        System.out.println("Enter the value of c:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if ( a >= b && a >= c){
            System.out.println("a is greatest");
        }else if(b >= a && b >= c ) {
            System.out.println("b is greatest");
        }else {
            System.out.println("c is greatest");
        }
    }
}
