package shuangzhizhen;

import java.util.Arrays;

public class yidongling {
    public static void main(String[] args) {
        int[] nums = {0,1,0,3,12};
        int[] nums1 = {0,0};
//        int[] ints = moveZeroes(nums);
//        System.out.println(Arrays.toString(ints));

        moveZeroes1(nums1);
    }




    /*
    * 双指针（快慢指针）
    * */
    public static int[] moveZeroes(int[] nums) {
        int i = 0;
        int j = 0;
        //从头开始,确保原有数组元素的顺序
        while (j < nums.length) {
            if (nums[j] != 0) {
                int t = nums[i];
                nums[i] = nums[j];
                nums[j] = t;
                i++;
            }
            j++;
        }
        return nums;
    }


    /*
    * 自己实现的
    * */
    public static void moveZeroes1(int[] nums) {
        int index1 = 0;
        int index2 = 1;
        while(index2 < nums.length){
            while(nums[index1] != 0){
                index1++;
                index2++;
                if(index2 >= nums.length){
                    break;
                }
            }
            while(nums[index2] == 0){
                index2++;
                if(index2 >= nums.length){
                    break;
                }
            }
            int temp = nums[index1];
            nums[index1] = nums[index2];
            nums[index2] = temp;
        }
    }
}
