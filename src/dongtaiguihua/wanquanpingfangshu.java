package dongtaiguihua;

public class wanquanpingfangshu {

    public static void main(String[] args) {
        System.out.println(numSquare(13));
    }


    /*
    * 多看，多理解
    * */
    public static int numSquare(int n){
        int[] dp = new int[n + 1];
        if (n < 4){
            return n;
        }
        for (int i = 0; i <= n; i++) {
            dp[i] = i;
        }
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j * j <= i; j++) {
                //核心逻辑
                dp[i] = Math.min(dp[i], dp[i - j * j] + 1);
            }
        }
        return dp[n];
    }
}
