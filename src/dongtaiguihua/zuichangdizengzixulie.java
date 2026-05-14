package dongtaiguihua;

import java.util.Arrays;

public class zuichangdizengzixulie {

    public static void main(String[] args) {
        int[] nums = {1,3,6,7,9,4,10,5,6};
        System.out.println(lengthOfLIS(nums));
    }


    /*
     * 动态规划O(n^2)
     * dp[i] 表示以 nums[i] 结尾的最长递增子序列长度
    * */
    public static int lengthOfLIS(int[] nums){
        int[] dp = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            dp[i] = 1;
        }
        for (int i = 1; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]){
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
        }
        Arrays.sort(dp);
        return dp[nums.length - 1];
    }



    /*
    * 贪心+二分O(nlogn)
    * 贪心：每次都选择当前位置的数，如果比之前的数大，则加入到结果中
    * 二分：查找当前数在结果中的位置，替换为当前数
    * */
    public static int lengthOfLIS1(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        // tails[i] 表示长度为 i+1 的递增子序列的最小尾部元素
        int[] tails = new int[nums.length];
        int size = 0;

        for (int num : nums) {
            // 二分查找插入位置
            int left = 0, right = size;
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (tails[mid] < num) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }

            tails[left] = num;
            if (left == size) {
                size++;
            }
        }

        return size;
    }

}
