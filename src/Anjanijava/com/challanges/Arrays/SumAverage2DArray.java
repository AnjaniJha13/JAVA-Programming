package Anjanijava.com.challanges.Arrays;

import Anjanijava.com.Arrays.Array2DUtility;

public class SumAverage2DArray {
    public static void main(String[] args) {
        System.out.println("Welcome to the 2D Array Sum and Average\n");
        int[][] numArr = Array2DUtility.inputArray();
        long sum = sum(numArr);
        double avg = average(numArr);
        System.out.println("Your sum of the array is: " + sum);
        System.out.println("Your average of the array is :" + avg);
    }

    public static long sum(int[][] numArr) {
        long sum = 0;
        int i = 0;
        while ( i < numArr.length) {
            int j = 0;
            while ( j < numArr[i].length) {
                sum += numArr[i][j];
                j++;
            }
            i++;
        }
        return sum;
    }

    public static double average(int[][] numArr) {
        if (numArr.length == 0) {
            return 0;
        }
        int rows = numArr.length;
        int cols = numArr[0].length;
        double size = rows * cols;
        return sum(numArr) / size;
    }
}
