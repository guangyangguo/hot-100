package zichuan;

import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;

public class huadongchuangkouzuidazhi {

    public static void main(String[] args) {
        int nums[] = {1,3,-1,-3,5,3,6,7};
        int nums1[] = {1,-1};
        int nums2[] = {7,2,4};
        System.out.println(Arrays.toString(maxSlidingWindow1(nums2,2)));
    }



    /*
     * 单调双端队列
     * */
    public static int[] maxSlidingWindow1(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) {
            return new int[0];
        }
        int n = nums.length;
        int[] result = new int[n - k + 1];
        Deque<Integer> deque = new LinkedList<>(); // 存储索引
        for (int i = 0; i < n; i++) {
            // 移除超出窗口范围的元素
            //i - k + 1 是当前窗口的左边界
            //如果队首索引小于左边界，说明该索引已超出窗口范围
            //必须移除这些无效索引
            while (!deque.isEmpty() && deque.peekFirst() < i - k + 1) {
                deque.pollFirst();
            }
            // 维护单调递减队列
            //新元素 nums[i] 比队尾元素大时
            //队尾元素永远不可能成为后续窗口的最大值
            //可以安全地移除队尾元素
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);

            // 当窗口形成后开始记录结果
            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }
        return result;
    }





    /*
    * 暴力解，超时
    * */
    public static int[] maxSlidingWindow(int[] nums,int k){
        int len = nums.length;
        int[] res = new int[len - k + 1];
        int max = nums[0];
        for (int i = 0; i < k; i++) {
            max = Math.max(max, nums[i]);
        }
        res[0] = max;
        for (int i = k; i < len; i++) {
            if (k == 1){
                res[i-k+1] = nums[i];
            }else {
                res[i-k+1] = getGetmax(nums, k, i);
            }
        }
        return res;
    }
    private static int getGetmax(int[] nums, int k, int i) {
        int max = nums[i];
        for (int j = i - k + 1; j <= i; j++) {
            max = Math.max(max, nums[j]);
        }
        return max;
    }



    /*
    * 优化的暴力法,超时
    * */
    public static int[] maxSlidingWindow2(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) return new int[0];

        int n = nums.length;
        int[] result = new int[n - k + 1];

        for (int i = 0; i <= n - k; i++) {
            int max = nums[i];
            for (int j = i + 1; j < i + k; j++) {
                max = Math.max(max, nums[j]);
            }
            result[i] = max;
        }

        return result;
    }

}
