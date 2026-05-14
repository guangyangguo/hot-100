package juzhen;

public class sousuoerweijuzhen2 {

    public static void main(String[] args) {
        int[][] matrix = new int[][]{{1,4,7,11,15},{2,5,8,12,19},{3,6,9,16,22},{10,13,14,17,24},{18,21,23,26,30}};
        System.out.println(searchMatrix(matrix, 5));
    }



    /*
    * 从右上角开始，向右下角搜索
    * */
    public static boolean searchMatrix(int[][] matrix, int target) {
        int row = 0;
        int col = matrix[0].length-1;
        int start = matrix[row][col];
        while (start != target){
            if (start > target){
                col--;
            } else if (start < target) {
                row++;
            }
            if (col < 0 || row >= matrix.length){
                break;
            }
            start = matrix[row][col];
        }
        if (start == target){
            return true;
        }
        return false;
    }
}
