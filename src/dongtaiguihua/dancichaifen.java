package dongtaiguihua;

import java.util.List;

public class dancichaifen {

    public static void main(String[] args) {
        String s = "aaaaaaa";
        List<String> wordDict = List.of("aaaa", "aaa");
        System.out.println(wordBreak(s, wordDict));
    }



    /*
    * 动态规划
    * */
    public static boolean wordBreak(String s, List<String> wordDict){
        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;

        for (int i = 1; i <= s.length(); i++) {
            for (int j = 0; j < i; j++) {
                // dp[j] 表示前j个字符可以被拆分
                // s.substring(j, i) 表示从位置j到i-1的子串是否在字典中
                if (dp[j] && wordDict.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }

        return dp[s.length()];
    }


    /*
    * 有缺陷，对于输入"aaaaaaa"，"aaaa", "aaa"
    * 会输出false，但是实际上是true
    * */
    public static boolean wordBreak1(String s, List<String> wordDict){
        boolean dp[] = new boolean[s.length() + 1];
        dp[0] = true;
        int start = 0;
        for (int i = 0; i < s.length(); i++) {
            String str = s.substring(start, i + 1);
            for (String string : wordDict) {
                if (str.equals(string)){
                    dp[i + 1] = true;
                    start = i + 1;
                }
            }
        }
        if (dp[s.length()] == true){
            return true;
        }
        return false;
    }
}
