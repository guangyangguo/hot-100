package jiqiao;

import java.util.Arrays;

public class xiayigepailie {

    public static void main(String[] args) {
        int[] nums = {3,2,1};
        nextPermutation(nums);
        System.out.println(Arrays.toString(nums));
    }

    public static void nextPermutation(int[] nums) {
        // 步骤1: 从右往左找第一个递减位置
        int i = nums.length - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i--;
        }
        // 如果找到了递减位置
        if (i >= 0) {
            // 步骤2: 从右往左找第一个大于nums[i]的数
            int j = nums.length - 1;
            while (j >= 0 && nums[j] <= nums[i]) {
                j--;
            }
            // 步骤3: 交换nums[i]和nums[j]
            swap(nums, i, j);
        }
        // 步骤4: 反转i+1到末尾的部分
        reverse(nums, i + 1);
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private static void reverse(int[] nums, int start) {
        int end = nums.length - 1;
        while (start < end) {
            swap(nums, start, end);
            start++;
            end--;
        }
    }

}
