package juzhen;

import java.util.ArrayList;
import java.util.List;

public class luoxuanjuzhen {

    public static void main(String[] args) {
        int[][] matrix = {{1,2,3,4},{5,6,7,8},{9,10,11,12}};
        System.out.println(spiraOrder(matrix));
    }


    public static List<Integer> spiraOrder(int[][] matrix){
        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;
        List<Integer> list = new ArrayList<>();
        while (top <= bottom && left <= right){
          // 从左到右遍历上边界
          for (int col = left; col <= right; col++){
              list.add(matrix[top][col]);
          }
          top++;
          // 从上到下遍历右边界
          for (int row = top; row <= bottom; row++){
              list.add(matrix[row][right]);
          }
          right--;

          if (top <= bottom){
              // 从右到左遍历下边界
              for (int col = right; col >= left; col--){
                  list.add(matrix[bottom][col]);
              }
              bottom--;
          }

          if (left <= right){
              // 从下到上遍历左边界
              for (int row = bottom; row >= top; row--){
                  list.add(matrix[row][left]);
              }
              left++;
          }
        }
        return list;
    }
}
