package dongtaiguihua;

public class dajiajieshe {

    public static void main(String[] args) {
        int[] nums = {2,1,1,2};
        System.out.println(rob(nums));
    }


    /*
    * 动态规划
    * */
    public static int rob(int[] nums){
        if (nums.length == 1){
            return nums[0];
        }else if (nums.length == 2){
            return Math.max(nums[0],nums[1]);
        }
        int[] dp = new int[nums.length];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0],nums[1]);
        for (int i = 2; i < nums.length; i++) {
            //核心逻辑：当前位置的最大金额 = 前一个位置的最大金额 或 当前位置的金额 + 前前一个位置的最大金额
            dp[i] = Math.max(dp[i-1],nums[i] + dp[i-2]);
        }
        return dp[nums.length-1];
    }
}
