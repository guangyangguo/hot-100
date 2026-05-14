package jiqiao;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class duoshuyuansu {

    public static void main(String[] args) {
        int[] nums = {2,2,1,1,1,2,1};
        System.out.println(majorityElement(nums));
    }


    /*
    * 投票算法：
    * 时间复杂度O(n)
    * */
    public static int majorityElement(int[] nums) {
        int candidate = nums[0];
        int count = 1;
        for (int i = 1; i < nums.length; i++) {
            if (count == 0) {
                candidate = nums[i];
                count = 1;
            } else if (nums[i] == candidate) {
                count++;
            } else {
                count--;
            }
        }

        return candidate;
    }


    /*
    * 时间复杂度O(nlogn)
    * */
    public static int majorityElement1(int[] nums){
        Arrays.sort(nums);
        return nums[nums.length / 2];
    }
}
