package duoweidongtaiguihua;

public class bianjijuli {

    public static void main(String[] args) {
        String word1 = "horse";
        String word2 = "ros";
        System.out.println(minDistance(word1,word2));
    }


    /*
    * 这原本是hard题,还是难的
    * dp[i][j] 表示 word1前i个字符 转换成 word2前j个字符的最少操作次数
    * */
    public static int minDistance(String word1, String word2){
        int m = word1.length();
        int n = word2.length();

        // dp[i][j] 表示 word1前i个字符 转换成 word2前j个字符的最少操作次数
        int[][] dp = new int[m + 1][n + 1];

        // 初始化边界条件
        // word1转换到word2的空字符串需要i次删除操作
        for (int i = 0; i <= m; i++) {
            dp[i][0] = i;
        }

        // 空字符串转换成word2前j个字符需要j次插入操作
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j;
        }

        // 填充dp数组
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    // 字符相同，不需要操作
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    // 字符不同，取三种操作的最小值
                    dp[i][j] = Math.min(
                            dp[i - 1][j] + 1,     // 删除word1[i-1]
                            Math.min(
                                    dp[i][j - 1] + 1, // 在word1末尾插入word2[j-1]
                                    dp[i - 1][j - 1] + 1 // 将word1[i-1]替换为word2[j-1]
                            )
                    );
                }
            }
        }

        return dp[m][n];
    }
}
