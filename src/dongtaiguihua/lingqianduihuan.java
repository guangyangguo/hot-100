package dongtaiguihua;

public class lingqianduihuan {

    public static void main(String[] args) {
        int[] coins = {1, 2, 5};
        System.out.println(coinChange(coins, 11));
    }


    /*
    * 多看，多理解
    * */
    public static int coinChange(int[] coins,int amount){
        if (amount == 0){
            return 0;
        }
        int[] dp = new int[amount + 1];
        for (int i = 0; i <= amount; i++) {
            dp[i] = amount + 1;
        }
        dp[0] = 0;
        //这里的循环是可以交换的，即外层是coins.length，内层是amount也是可以的
        for (int i = 0; i <= amount; i++) {
            for (int j = 0; j < coins.length; j++) {
                if (i >= coins[j]){
                    dp[i] = Math.min(dp[i], dp[i - coins[j]] + 1);
                }
            }

        }
        if (dp[amount] == amount + 1){
            return -1;
        }
        return dp[amount];
    }
}
