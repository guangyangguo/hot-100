package zichuan;

import java.util.HashMap;
import java.util.Map;

public class heweiKdezishuzu {
    public static void main(String[] args) {
        int[] nums = {1,2,3};
        int k = 3;
        System.out.println(subarray(nums, k));
    }



    /*
    * 前缀和的思路，没懂！！！
    * */
    public static int subarray(int[] nums,int k){
        // 记录每个前缀和值出现的次数
        Map<Integer, Integer> prefixSumCount = new HashMap<>();
        // 初始化，前缀和为0出现1次（表示空数组）
        prefixSumCount.put(0, 1);

        int result = 0;
        int prefixSum = 0;

        // 遍历数组计算前缀和
        for (int i = 0; i < nums.length; i++) {
            // 更新前缀和
            prefixSum += nums[i];

            // 查找是否存在前缀和为(prefixSum - k)的历史记录
            // 如果存在，则说明有子数组和为k
            int target = prefixSum - k;
            if (prefixSumCount.containsKey(target)) {
                result += prefixSumCount.get(target);
            }

            // 如果不是差值为k，就将当前和的出现次数加1(如果之前没有出现过，默认次数为0)
            prefixSumCount.put(prefixSum, prefixSumCount.getOrDefault(prefixSum, 0) + 1);
        }

        return result;
    }

}
