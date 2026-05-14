package juzhen;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class juzhenzhiling {

    public static void main(String[] args) {
        System.out.println(11);
    }


    /*
    * 最优解,清除算法
    * */
    public static void setZeroesBest(int[][] matrix) {
        boolean firstRowZero = false;
        boolean firstColZero = false;
        // 检查第一行是否有0
        for (int j = 0; j < matrix[0].length; j++) {
            if (matrix[0][j] == 0) {
                firstRowZero = true;
                break;
            }
        }
        // 检查第一列是否有0
        for (int i = 0; i < matrix.length; i++) {
            if (matrix[i][0] == 0) {
                firstColZero = true;
                break;
            }
        }
        // 使用第一行和第一列作为标记
        for (int i = 1; i < matrix.length; i++) {
            for (int j = 1; j < matrix[0].length; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }
        // 根据标记置零
        for (int i = 1; i < matrix.length; i++) {
            for (int j = 1; j < matrix[0].length; j++) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }
        // 处理第一行
        if (firstRowZero) {
            Arrays.fill(matrix[0], 0);
        }
        // 处理第一列
        if (firstColZero) {
            for (int i = 0; i < matrix.length; i++) {
                matrix[i][0] = 0;
            }
        }
    }



    /*
    * 时间复杂度高
    * */
    public static void setZeroes1(int[][] matrix){
        List<Integer> hang = new ArrayList<>();
        List<Integer> lie = new ArrayList<>();
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == 0) {
                    hang.add(i);
                    lie.add(j);
                }
            }
        }
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (hang.contains(i) || lie.contains(j)) {
                    matrix[i][j] = 0;
                }
            }
        }
    }
}
