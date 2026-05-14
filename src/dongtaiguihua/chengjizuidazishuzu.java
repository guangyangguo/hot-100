package dongtaiguihua;

import java.util.Arrays;

public class chengjizuidazishuzu {

    public static void main(String[] args) {
        int[] nums = {-1,-2,-9,-6};
        System.out.println(maxProduct(nums));
    }


    /*
    * 由于有负数，所以要记录最小值，因为最小值乘以当前值有可能得到最大值
    * 时间复杂度较大,主要是因为Arrays.sort(dp);引入的
    * */
    public static int maxProduct(int[] nums){
        int[] dp = new int[nums.length];
        int[] dp2 = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            dp[i] = nums[i];
            dp2[i] = nums[i];
        }
        // 动态规划状态转移
        for (int i = 1; i < nums.length; i++) {
            // 当前位置的最大乘积：前一位最大值*当前值、前一位最小值*当前值、当前值 三者取最大
            dp[i] = Math.max(Math.max(dp[i-1] * nums[i], dp2[i-1] * nums[i]), nums[i]);
            // 当前位置的最小乘积：前一位最大值*当前值、前一位最小值*当前值、当前值 三者取最小
            dp2[i] = Math.min(Math.min(dp[i-1] * nums[i], dp2[i-1] * nums[i]), nums[i]);
        }
        Arrays.sort(dp);
        return dp[nums.length - 1];
    }


    /*
    * 用result 保存结果，不用排序，时间复杂度O(n)
    * */
    public static int maxProduct1(int[] nums){
        int[] dp = new int[nums.length];
        int[] dp2 = new int[nums.length];
        int result = nums[0];
        for (int i = 0; i < nums.length; i++) {
            dp[i] = nums[i];
            dp2[i] = nums[i];
        }
        // 动态规划状态转移
        for (int i = 1; i < nums.length; i++) {
            // 当前位置的最大乘积：前一位最大值*当前值、前一位最小值*当前值、当前值 三者取最大
            dp[i] = Math.max(Math.max(dp[i-1] * nums[i], dp2[i-1] * nums[i]), nums[i]);
            // 当前位置的最小乘积：前一位最大值*当前值、前一位最小值*当前值、当前值 三者取最小
            dp2[i] = Math.min(Math.min(dp[i-1] * nums[i], dp2[i-1] * nums[i]), nums[i]);
            result = Math.max(result, dp[i]);
        }
        return result;

    }
}
