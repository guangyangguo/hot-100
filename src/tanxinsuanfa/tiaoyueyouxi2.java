package tanxinsuanfa;

public class tiaoyueyouxi2 {

    public static void main(String[] args) {
        int[] nums = {2,3,1,1,4,1,1,1,9,1,9,1,1};
        System.out.println(jump(nums));
    }



    /*
    * 维护的是在每一跳的范围内寻找能使下一跳到达最远位置的点
    * */
    public static int jump(int[] nums){
        if (nums.length <= 1) {
            return 0;
        }

        int jumps = 0;          // 跳跃次数
        int currentEnd = 0;     // 当前跳跃能到达的最远位置
        int farthest = 0;       // 下一跳能到达的最远位置

        // 注意：不需要处理最后一个位置，因为目标就是到达最后一个位置
        for (int i = 0; i < nums.length - 1; i++) {
            // 更新在当前范围内下一跳能到达的最远位置
            farthest = Math.max(farthest, i + nums[i]);

            // 如果已经到达当前跳跃的边界，必须进行下一跳
            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;  // 更新当前跳跃的最远位置

                // 提前判断是否已经能到达终点
                if (currentEnd >= nums.length - 1) {
                    break;
                }
            }
        }

        return jumps;
    }
}
