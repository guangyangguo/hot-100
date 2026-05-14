package putongshuzu;

import java.util.Arrays;

public class lunzhuanshuzu {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5,6,7};
        int k = 3;
        System.out.println(Arrays.toString(rotate(nums, k)));
    }



    public static int[] rotate(int[] nums,int k){
        int len = nums.length;
        k = k % len;
        int[] temp = new int[len];

        // 正确的旋转逻辑：将元素放到旋转后的位置
        for (int i = 0; i < len; i++) {
            temp[(i + k) % len] = nums[i];
        }

        // 将结果复制回原数组
        for (int i = 0; i < len; i++) {
            nums[i] = temp[i];
        }

        // 直接在方法内输出结果
        return nums;
    }
}
