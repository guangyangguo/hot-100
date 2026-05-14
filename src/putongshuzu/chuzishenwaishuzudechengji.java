package putongshuzu;

import java.util.Arrays;

public class chuzishenwaishuzudechengji {
    public static void main(String[] args) {
        int nums[] = {1,2,3,4};
        int[] res = productExceptSelf(nums);
        System.out.println(Arrays.toString(res));
    }


    /*
    * 说实话，有点绕
    * */
    public static int[] productExceptSelf(int[] nums) {
        int len = nums.length;
        int[] res = new int[len];
        int[] left = new int[len];   // 修改：改成len大小
        int[] right = new int[len];  // 修改：改成len大小

        // 计算每个位置左边所有数的乘积
        left[0] = 1;  // 第一个位置左边没有数，设为1
        for (int i = 1; i < len; i++) {
            left[i] = left[i-1] * nums[i-1];
        }

        // 计算每个位置右边所有数的乘积
        right[len-1] = 1;  // 最后一个位置右边没有数，设为1
        for (int i = len-2; i >= 0; i--) {
            right[i] = right[i+1] * nums[i+1];
        }

        // 结果 = 左边的乘积 × 右边的乘积
        for (int i = 0; i < len; i++) {
            res[i] = left[i] * right[i];
        }

        return res;
    }
}
