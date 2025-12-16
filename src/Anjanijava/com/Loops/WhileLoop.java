package Anjanijava.com.Loops;

import java.util.Scanner;

public class WhileLoop {
    public static void main(String[] args) {
        int i = 1; // initialization
        while ( i <= 10) { // condition
            System.out.println(i); // actual work
            i = i + 1; // updating the condition
        }

        //Reverse order
        int count = 500;
        while (count >= 200) {
            System.out.println(count);
            count = count - 1;
        }


        //5 inputs from user
        Scanner input = new Scanner(System.in);
        int j = 0;
        while ( j  < 5) {
            int inp = input.nextInt();
            System.out.println("Number is:" + inp);
            j = j + 1;
        }
    }
}
