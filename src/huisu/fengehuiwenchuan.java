package huisu;

import java.util.ArrayList;
import java.util.List;

public class fengehuiwenchuan {

    public static void main(String[] args) {
        String s = "aab";
        System.out.println(partition(s));
    }



    /*
    * 需要注意的是可以分割成任意数量的子串，即切的刀数不确定
    * 当我们处理了一个回文子串后，将剩余的字符串作为字符串回溯处理
    * */
    public static List<List<String>> partition(String s){
        int start = 0;
        List<String> current = new ArrayList<>();
        List<List<String>> result = new ArrayList<>();
        backtrack(s, start, current, result);
        return result;
    }
    private static void backtrack(String s, int start, List<String> current, List<List<String>> result){
        // 递归终止条件：当start到达字符串末尾时，说明找到一种有效分割方案
        if (start == s.length()) {
            result.add(new ArrayList<>(current)); // 需要创建新的ArrayList副本
            return;
        }

        // 尝试不同的分割点
        for (int i = start; i < s.length(); i++) {
            if (isPalindrome(s, start, i)){
                current.add(s.substring(start, i + 1));
                backtrack(s, i + 1, current, result);
                current.remove(current.size() - 1); // 回溯
            }
        }
    }
    private static boolean isPalindrome(String s, int start, int end){
        while (start < end){
            if (s.charAt(start) != s.charAt(end)){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

}
