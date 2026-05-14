package dongtaiguihua;

import java.util.Arrays;

public class fengedengheziji {

    public static void main(String[] args) {
        int[] nums = {2,2,1,1};
        System.out.println(canPartition(nums));
    }



    /*
    * 正确思路:是否存在一个子集，使得这个子集的和等于总和的一半
    * 转移方程：dp[j] = dp[j] || dp[j - num];不是很理解，多看看
    * */
    public static boolean canPartition(int[] nums){
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }
        if (sum % 2 != 0){
            return false;
        }
        int target = sum / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;

        // 对每个数字进行遍历
        for (int num : nums) {
            // 从后往前更新，避免重复使用同一个数字
            for (int j = target; j >= num; j--) {
                dp[j] = dp[j] || dp[j - num];
            }
        }

        return dp[target];
    }











    /*
    * 错误的方法，int[] nums = {2,2,1,1};就无法解决
    * */
    public static boolean canPartition1(int[] nums){
        Arrays.sort(nums);
        for (int i = 0; i < nums.length; i++) {
            int sum1 = getsum(nums,0,i);
            int sum2 = getsum(nums,i+1,nums.length-1);
            if(sum1 == sum2){
                return true;
            }
        }
        return false;
    }
    public static int getsum(int[] nums,int start,int end){
        int sum = 0;
        for (int i = start ; i <= end; i++) {
            sum += nums[i];
        }
        return sum;
    }
}
