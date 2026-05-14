package juzhen;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class xuanzhuantuxiang {

    public static void main(String[] args) {
        int[][] matrix = {{1,2,3},{4,5,6},{7,8,9}};
        rotate(matrix);
        for (int i = 0; i < matrix.length; i++) {
            int[] row = matrix[i];
            System.out.println(Arrays.toString(row));
        }
    }


    /*
    * 解法比较带技巧：先将矩阵转置，然后将每一行翻转
    * */
    public static void rotate(int[][] matrix){
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < i; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        for (int i = 0; i < matrix.length; i++) {
            int[] row = matrix[i];
            reverseint(row);
        }
    }


    public static void reverseint(int[] row){
        int left = 0;
        int right = row.length - 1;
        while (left < right){
            int temp = row[left];
            row[left] = row[right];
            row[right] = temp;
            left++;
            right--;
        }
    }
}
