package Anjanijava.com.Arrays;
import java.util.Scanner;

public class Array2DUtility {
    public static int[][] inputArray() {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter the number of rows: ");
        int rows = input.nextInt();
        System.out.println("Please enter the number of the columns: ");
        int columns = input.nextInt();
        int[][] numArray = new int[rows][columns];

        int i = 0;
        while (i < rows) {
            int j = 0;
            while (j < columns) {
                System.out.println("Please enter element row: " + ( i + 1) +
                        ", column: " + (j + 1) + " :");
                numArray[i][j] = input.nextInt();
                j++;
            }
            i++;
        }
        return numArray;
    }
}
