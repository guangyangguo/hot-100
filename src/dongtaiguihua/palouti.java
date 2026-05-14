package dongtaiguihua;

public class palouti {

    public static void main(String[] args) {
        System.out.println(11);
    }


    /*
    * 经典dp问题(可画图来辅助理解)
    * */
    public static int climbStairs(int n){
        // 边界条件处理
        if (n <= 2) {
            return n;
        }

        // dp[i] 表示到达第i阶的方法数
        // 由于只需要前两个状态，可以用两个变量优化空间
        int prev2 = 1; // dp[1] = 1
        int prev1 = 2; // dp[2] = 2

        // 从第3阶开始计算
        for (int i = 3; i <= n; i++) {
            int current = prev1 + prev2; // dp[i] = dp[i-1] + dp[i-2]
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }
}
