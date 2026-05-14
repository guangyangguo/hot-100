package putongshuzu;

import java.util.HashMap;
import java.util.Map;

public class zuidazishuzuhe {
    public static void main(String[] args) {
        int[] nums = {-2,-1};
        System.out.println(maxSubArray(nums));
    }


    /*
    * Kadane算法（动态规划的一种）
    * 核心是衡量过去收益加上今天收益与单独今天收益哪个大，如果加上大，那就加，如果单独今天收益大，则放弃过去的所有收益
    * */
    public static int maxSubArray(int[] nums){
        int presum = nums[0];
        int result = nums[0];
        if (nums.length == 1){
            return result;
        }
        for (int i = 1; i < nums.length; i++) {
            presum += nums[i];
            if (presum >= nums[i]){
                result = Math.max(presum,result);
            }else{
                presum = nums[i];
                result = Math.max(nums[i],result);
            }
        }

        return result;
    }


    /*
    * 暴力解，超时
    * */
    public static int maxSubArray1(int[] nums){
        int maxsum = nums[0];
        int sum = 0;
        int len = nums.length;
        if (len == 1){
            return nums[0];
        }
        for (int i = 0; i < len; i++) {
            sum = 0;
            for (int j = i; j < len; j++) {
                sum += nums[j];
                maxsum = Math.max(sum,maxsum);
            }
        }
        return maxsum;
    }



}
