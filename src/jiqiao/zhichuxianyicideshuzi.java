package jiqiao;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class zhichuxianyicideshuzi {

    public static void main(String[] args) {
        int[] nums = {4,1,2,1,2};
        System.out.println(singleNumber(nums));
    }


    /*
    * 异或解法：
    * a ^ a = 0
    * a ^ 0 = a
    * */
    public static int singleNumber(int[] nums){
        int result = 0;
        for (int num : nums) {
            result ^= num;  // 异或运算
        }
        return result;
    }


    /*
    * 时间复杂度较高
    * */
    public static int singleNumber1(int[] nums){
        Map<Integer,Integer> mp = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            //getOrDefault(key,defaultValue)返回指定键所映射的值
            mp.put(nums[i],mp.getOrDefault(nums[i],0) + 1);
        }
        Set<Map.Entry<Integer, Integer>> entries = mp.entrySet();
        for (Map.Entry<Integer, Integer> entry : entries) {
            if (entry.getValue() == 1){
                return entry.getKey();
            }
        }
        return 0;
    }
}
