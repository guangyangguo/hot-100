package erfenchazhao;

public class sousuoerweijuzhen {
    public static void main(String[] args) {
        int[][] matrix = {{1,3,5,7},{10,11,16,20},{23,30,34,60}};
        int target = 5;
        boolean res = searchMatrix(matrix,target);
        System.out.println(res);
    }



    /*
    * 二分
    * */
    public static boolean searchMatrix(int[][] matrix,int target){
        for (int i = 0; i < matrix.length; i++) {
            // 判断当前行是否满足二分查找的条件
            //也可以对矩阵的第一列的元素二分查找，找到最后一个不大于目标值的元素，然后在该元素所在行中二分查找目标值是否存在
            if (matrix[i][0] <= target && matrix[i][matrix[i].length - 1] >= target){
                int left = 0;
                int right = matrix[i].length;
                while (left < right){
                    int mid = left + (right - left) / 2;
                    if (matrix[i][mid] == target){
                        return true;
                    }else if (matrix[i][mid] < target){
                        left = mid + 1;
                    }else {
                        right = mid;
                    }
                }
            }else {
                continue;
            }
        }
        return false;
    }



    /*
    * 暴力
    * */
    public static boolean searchMatrix1(int[][] matrix,int target){
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == target){
                    return true;
                }
            }
        }
        return false;
    }
}
