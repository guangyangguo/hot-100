package zichuan;

import javax.swing.*;
import java.util.*;

public class zuixiaofugaizichuan {

    public static void main(String[] args) {
        String s = "ADOBECODEBANC";
        String t = "ABC";
        String res = minWindow(s,t);
        System.out.println(res);
    }


    /*
    * 滑动窗口解法，很巧妙，时间复杂度O(n)
    * */
    public static String minWindow(String s, String t) {
        if (s.length() < t.length()) {
            return "";
        }
        // 1. 统计目标字符串t中每个字符的需求数量
        Map<Character, Integer> need = new HashMap<>();
        for (char c : t.toCharArray()) {
            need.put(c, need.getOrDefault(c, 0) + 1);
        }
        // 2. 初始化滑动窗口变量
        Map<Character, Integer> window = new HashMap<>(); // 记录窗口中字符的实际数量
        int left = 0, right = 0;                          // 滑动窗口的左右边界
        int matchedChars = 0;                             // 窗口中已经满足需求数量的字符种类数
        int minLen = Integer.MAX_VALUE;                   // 最小窗口长度
        int bestStart = 0;                                // 最小窗口的起始位置
        // 3. 开始滑动窗口
        while (right < s.length()) {
            // 3.1 右边界扩展：将新字符加入窗口
            char rightChar = s.charAt(right);
            right++;
            // 如果是目标字符，则更新窗口统计
            if (need.containsKey(rightChar)) {
                window.put(rightChar, window.getOrDefault(rightChar, 0) + 1);
                // 如果该字符的数量刚好满足需求，匹配字符种类数+1
                if (window.get(rightChar).equals(need.get(rightChar))) {
                    matchedChars++;
                }
            }
            // 3.2 已经找到了一个符合条件的，接下来，左边界收缩尝试找到更短的
            while (matchedChars == need.size()) {
                // 更新最小窗口信息
                if (right - left < minLen) {
                    minLen = right - left;
                    bestStart = left;
                }
                // 移除左边界字符
                char leftChar = s.charAt(left);
                left++;
                // 如果移除的是目标字符，更新窗口统计
                if (need.containsKey(leftChar)) {
                    // leftchar这个字符的数量不满足了，所以匹配字符种类数-1
                    if (window.get(leftChar).equals(need.get(leftChar))) {
                        matchedChars--;
                    }
                    //将窗口中该字符数量减1
                    window.put(leftChar, window.get(leftChar) - 1);
                }
            }
        }
        // 4. 返回结果
        if (minLen == Integer.MAX_VALUE){
            return "";
        }
        return s.substring(bestStart, bestStart + minLen);
    }




    /*
    * 暴力解，超时
    * */
    public static String minWindow1(String s, String t) {
        if (s.length() < t.length()) {
            return "";
        }
        // 1. 统计目标字符串t中每个字符的需求数量
        Map<Character, Integer> need = new HashMap<>();
        for (char c : t.toCharArray()) {
            need.put(c, need.getOrDefault(c, 0) + 1);
        }
        String result = "";
        int minLen = Integer.MAX_VALUE;
        // 2. 枚举所有可能的子串
        for (int i = 0; i < s.length(); i++) {
            for (int j = i + t.length() - 1; j < s.length(); j++) {
                String substr = s.substring(i, j + 1);
                // 3. 检查当前子串是否包含t中的所有字符
                if (containsAllChars(substr, need) && substr.length() < minLen) {
                    minLen = substr.length();
                    result = substr;
                }
            }
        }
        return result;
    }
    // 辅助方法：检查字符串是否包含目标的所有字符
    private static boolean containsAllChars(String str, Map<Character, Integer> need) {
        Map<Character, Integer> window = new HashMap<>();
        // 统计当前字符串中各字符的数量
        for (char c : str.toCharArray()) {
            window.put(c, window.getOrDefault(c, 0) + 1);
        }
        // 检查是否满足所有字符的需求
        for (Map.Entry<Character, Integer> entry : need.entrySet()) {
            char ch = entry.getKey();
            int count = entry.getValue();
            // 如果窗口中该字符的数量小于需求数量，返回false
            if (window.getOrDefault(ch, 0) < count) {
                return false;
            }
        }
        return true;
    }




}
