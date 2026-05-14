package dui;

import java.util.Arrays;

public class shuzuzhongdediKgezuidayuansu {

    public static void main(String[] args) {
        int[] nums = {3,2,1,5,6,4};
        int k = 2;
        System.out.println(findKthLargest(nums, k));
    }


    /**
     * 使用快速选择算法找到数组中第k大的元素
     * 时间复杂度: O(n) 平均情况
     * 空间复杂度: O(1)
     */
    public static int findKthLargest(int[] nums, int k) {
        int arrayLength = nums.length;
        // 转换为寻找第(n-k)小的元素（索引从0开始）
        return quickselect(nums, 0, arrayLength - 1, arrayLength - k);
    }

    /**
     * 快速选择算法实现
     * @param nums 待处理数组
     * @param left 左边界索引
     * @param right 右边界索引
     * @param targetIndex 目标元素在排序后数组中的索引位置
     * @return 第targetIndex小的元素
     */
    public static int quickselect(int[] nums, int left, int right, int targetIndex) {
        // 基本情况：当搜索范围只有一个元素时，直接返回
        if (left == right) {
            return nums[targetIndex];
        }

        // 选择基准元素（这里选择最左边的元素）
        int pivot = nums[left];
        int leftPointer = left - 1;
        int rightPointer = right + 1;

        // 双指针分区操作
        while (leftPointer < rightPointer) {
            // 从左边找到第一个大于等于基准的元素
            do {
                leftPointer++;
            } while (nums[leftPointer] < pivot);

            // 从右边找到第一个小于等于基准的元素
            do {
                rightPointer--;
            } while (nums[rightPointer] > pivot);

            // 如果两个指针还未相遇，则交换元素
            if (leftPointer < rightPointer) {
                int temp = nums[leftPointer];
                nums[leftPointer] = nums[rightPointer];
                nums[rightPointer] = temp;
            }
        }

        // 根据目标索引位置决定递归方向
        if (targetIndex <= rightPointer) {
            // 目标在左半部分
            return quickselect(nums, left, rightPointer, targetIndex);
        } else {
            // 目标在右半部分
            return quickselect(nums, rightPointer + 1, right, targetIndex);
        }
    }



    /*
    * 空间换时间，维护一个长度为k的数组res，遍历原数组，并不断更新这个res，便可得到结果
    * */



    /*
    *借助于快排，快排每次确定一个元素的最终位置，当k的位置确定后就可直接返回，没必要继续排序下去
    * */



    /*
    * Arrays.sort，底层是快速排序，时间复杂度是O(nlogn)
    * */
    public static int findKthLargest1(int[] nums, int k){
        Arrays.sort(nums);
        return nums[nums.length - k];
    }
}
