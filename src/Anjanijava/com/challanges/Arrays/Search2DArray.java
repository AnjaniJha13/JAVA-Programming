package Anjanijava.com.challanges.Arrays;
import Anjanijava.com.Arrays.Array2DUtility;

import java.util.Scanner;

public class Search2DArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to the 2D Array Search\n");
        int[][] numArr = Array2DUtility.inputArray();
        System.out.println("Now ,enter the number you want to serach");
        int num = input.nextInt();
        boolean isFound = search(numArr , num);
        if (isFound) {
            System.out.println("Your number was found");
        } else {
            System.out.println("Your number was not found");
        }
    }

    public static boolean search(int[][] numArr, int num) {
        int i = 0;
        while ( i < numArr.length) {
            int j = 0;
            while ( j < numArr.length) {
                if (numArr[i][j] == num) {
                    return true;
                }
                j++;
            }
            i++;
        }
        return false;
    }
}
