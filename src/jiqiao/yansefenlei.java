package jiqiao;

import java.lang.reflect.Array;
import java.util.*;

public class yansefenlei {

    public static void main(String[] args) {
        int[] nums = {2,0,2,1,1,0};
        sortColors(nums);
        System.out.println(Arrays.toString(nums));
    }


    /*
    * 三指针解法,遇到0，则与left位置交换，遇到2，则与right位置交换，遇到1，则直接跳过
    * */
    public static void sortColors(int[] nums) {
        int left = 0;      // 指向下一个放置0的位置
        int right = nums.length - 1;  // 指向下一个放置2的位置
        int current = 0;   // 当前遍历的位置

        while (current <= right) {
            if (nums[current] == 0) {
                // 遇到0，与left位置交换
                swap(nums, current, left);
                left++;
                current++;
            } else if (nums[current] == 2) {
                // 遇到2，与right位置交换
                swap(nums, current, right);
                right--;
                // 注意：这里current不自增，因为从right换来的元素还未处理
            } else {
                // 遇到1，直接跳过
                current++;
            }
        }
    }
    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }




    /*
    * 用map来统计出现次数，然后直接赋值给nums，注意mp.get()返回值可能为 null
    * */
    public static void sortColors1(int[] nums){
        Map<Integer,Integer> mp = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
        }
        Integer v0 = mp.get(0);
        Integer v1 = mp.get(1);
        Integer v2 = mp.get(2);
        if (v0 != null){
            for (int i = 0; i < v0; i++) {
                nums[i] = 0;
            }
        }
        if (v1 != null){
            if (v0 == null){
                v0 = 0;
            }
            for (int i = v0; i < v0+v1; i++) {
                nums[i] = 1;
            }
        }
        if (v2 != null){
            if (v0 == null){
                v0 = 0;
            }
            if (v1 == null){
                v1 = 0;
            }
            for (int i = v0+v1; i < v0+v1+v2; i++) {
                nums[i] = 2;
            }
        }
    }
}
