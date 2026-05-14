package haxi;

import java.util.*;

public class zuichanglianxuxulie {

    public static void main(String[] args) {
        int[] nums = {1,0,1,2};
        int[] nums1 = {100,4,200,1,3,2};
        System.out.println(longestConsecutive1(nums1));
    }


    //标准的O(n)解法
    public static int longestConsecutive1(int[] nums){
        if (nums == null || nums.length == 0) {
            return 0;
        }
        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }
        int maxLength = 0;
        for (int num : numSet) {
            // 只有当 num 是序列起点时，才开始计算！！！关键
            if (!numSet.contains(num - 1)) {
                int currentNum = num;
                int currentLength = 1;

                // 判断有没有后续的元素
                while (numSet.contains(currentNum + 1)) {
                    currentNum++;
                    currentLength++;
                }

                // 更新最大长度
                maxLength = Math.max(maxLength, currentLength);
            }
        }

        return maxLength;
    }



    /*
     * 逻辑清晰，不是很难，但该不是O(n)的时间复杂度，其中的排序就达到了O(nlogn)
     * */
    public static int longestConsecutive(int[] nums){
        if (nums.length == 0){
            return 0;
        }
        int res = 1;
        int max = res;
        Set<Integer> s = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            s.add(nums[i]);
        }
        Object[] array = s.toArray();
        Arrays.sort(array);
        //再次遍历不能再用原数组，要用去重后的数组
        for (int i = 0; i < array.length; i++) {
            if (s.contains((int)array[i] - 1)){
                res++;
                max = Math.max(max,res);
            }else {
                res = 1;
            }
        }
        return max;
    }

}
