package tanxinsuanfa;

public class tiaoyueyouxi {
    public static void main(String[] args) {
        int[] nums1 = {2,3,1,1,4};
        int[] nums2 = {2,5,0,0};
        System.out.println(canJump(nums2));
    }


    /*
    * 该方法维护的是能到达的最远的地方(maxReach)，如果能到达的最远位置索引 >= 数组最后一个位置索引，则说明能够到达
    * 别管是怎么到的最后一个位置，能到就行
    * */
    public static boolean canJump(int[] nums){
        // 特殊情况：如果数组只有一个元素，肯定能到达
        if (nums.length == 1) {
            return true;
        }

        // maxReach 表示从起点开始，能够到达的最远位置索引
        int maxReach = 0;

        // 遍历数组中的每一个位置
        for (int i = 0; i < nums.length; i++) {
            // 关键判断：如果当前位置 i 超过了我们目前能到达的最远位置 maxReach
            // 说明我们无法到达位置 i，自然也无法继续向后跳跃
            if (i > maxReach) {
                return false;
            }

            // 计算从当前位置 i 能够跳到的最远位置
            // 当前位置是 i，最多能跳 nums[i] 步，所以能到达的最远位置是 i + nums[i]
            int currentMaxReach = i + nums[i];

            // 更新全局能到达的最远位置
            // 如果从当前位置能跳得更远，就更新 maxReach
            if (currentMaxReach > maxReach) {
                maxReach = currentMaxReach;
            }

            // 提前结束优化：如果已经能到达或超过最后一个位置，直接返回 true
            // 最后一个位置的索引是 nums.length - 1
            if (maxReach >= nums.length - 1) {
                return true;
            }
        }

        // 遍历完成，说明能够到达最后一个位置
        return true;
    }


}
