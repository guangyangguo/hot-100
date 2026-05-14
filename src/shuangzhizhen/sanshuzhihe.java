package shuangzhizhen;

import java.util.*;
import java.util.stream.Collectors;

public class sanshuzhihe {
    public static void main(String[] args) {
        int[] nums = {-1,0,1,2,-1,-4};
        List<List<Integer>> lists = threeSum(nums);
        lists.forEach(System.out::println);
    }


//    三元组的第一个元素会产生相同的三元组组合：
//    假设数组为 [-1, -1, 0, 1, 2]
//    当 i=0 时，第一个 -1 可能产生三元组 [-1, 0, 1]
//    当 i=1 时，第二个 -1 同样可能产生三元组 [-1, 0, 1]
//    这样就产生了重复的三元组。


    /*
    * 双指针，排序后，固定第一个值，用两端指针寻找另外两个数
    * */
    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        // 边界条件检查
        if (nums == null || nums.length < 3) {
            return result;
        }
        // 排序数组，便于去重和使用双指针
        Arrays.sort(nums);
        // 外层循环固定第一个数
        for (int i = 0; i < nums.length - 2; i++) {
            // 如果当前数字大于0，则三数之和不可能为0（因为数组已排序）
            if (nums[i] > 0) {
                break;
            }
            // 跳过重复元素，避免出现重复三元组
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            // 使用双指针寻找另外两个数
            int left = i + 1;
            int right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    // 找到一个满足条件的三元组
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    // 跳过重复元素
                    while (left < right && nums[left] == nums[left + 1]) {
                        left++;
                    }
                    while (left < right && nums[right] == nums[right - 1]) {
                        right--;
                    }
                    // 移动指针继续寻找
                    left++;
                    right--;
                } else if (sum < 0) {
                    // 和小于0，需要增大，移动左指针
                    left++;
                } else {
                    // 和大于0，需要减小，移动右指针
                    right--;
                }
            }
        }
        return result;
    }




}
