package Anjanijava.com.challanges.Ifelse;
import java.util.Scanner;

public class Marks {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter marks: ");
        int marks = input.nextInt();
        if ( marks > 90){
            System.out.println("A");
        }else if (marks > 75){
            System.out.println("B");
        }else if(marks > 60) {
            System.out.println("C");
        }else if (marks > 50){
            System.out.println("D");
        } else {
            System.out.println("F");
        }
    }
}
