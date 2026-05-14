package haxi;

import java.util.HashMap;
import java.util.Map;

public class liangshuzhihe {


    /*
     * 它假设每种输入仅对应一个答案,题目固定了结果是两个数
     * */
    public static void main(String[] args) {
        int nums[] = {4,3,2};
        int target = 6;
        int[] result = twosumHash(nums, target);
        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i]);
        }
    }



    /*
    * 解1：暴力求解
    * */
    public static int[] twosum(int[] nums, int target){
        int[] result = new int[2];
        for(int i = 0;i < nums.length;i++){
            for(int j = i+1;j < nums.length;j++){
                if(nums[i]+nums[j] == target){
                    result[0] = i;
                    result[1] = j;
                }
            }
        }
        return result;
    }


    /*
     * 解2：哈希表解法，可打断点理解
     */
    public static int[] twosumHash(int[] nums, int target) {
        Map<Integer, Integer> hash = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            // 如果哈希表中存在complement，说明找到了两个数
            if (hash.containsKey(complement)) {//将差值作为key
                return new int[]{hash.get(complement), i};
            }
            // 将当前数字和索引存入哈希表
            hash.put(nums[i], i);
        }
        // 根据题目保证一定有解，这里不会执行到
        return new int[]{};
    }
}
