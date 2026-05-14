package huadongchuangkou;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class zhaodaozifuchuanzhongsuoyouzimuyiweici {

    public static void main(String[] args) {
        String s = "cbaebabacd";
        String p = "abc";
        System.out.println(findAnagrams(s,p));
    }

    /*
    * 滑动窗口解法
    * */
    public static List<Integer> findAnagrams(String s, String p) {
        List<Integer> result = new ArrayList<>();
        if (s.length() < p.length()) {
            return result;
        }
        // 创建模式串和滑动窗口的频率数组
        int[] patternFreq = new int[26];
        int[] windowFreq = new int[26];
        // 计算模式串p中各字符的频率
        for (char c : p.toCharArray()) {
            patternFreq[c - 'a']++;
        }
        int windowSize = p.length();
        // 初始化第一个窗口
        for (int i = 0; i < windowSize; i++) {
            windowFreq[s.charAt(i) - 'a']++;
        }
        // 检查第一个窗口是否为异位词
        if (Arrays.equals(patternFreq, windowFreq)) {
            result.add(0);
        }
        // 滑动窗口遍历字符串s的其余部分
        for (int i = windowSize; i < s.length(); i++) {
            // 添加新字符到窗口
            windowFreq[s.charAt(i) - 'a']++;
            // 移除窗口最左边的字符
            windowFreq[s.charAt(i - windowSize) - 'a']--;
            // 检查当前窗口是否为异位词
            if (Arrays.equals(patternFreq, windowFreq)) {
                result.add(i - windowSize + 1);
            }
        }
        return result;
    }



    /*
    * 时间复杂度大
    * */
    public static List<Integer> findAnagrams1(String s,String p){
        List<Integer> list = new ArrayList<>();
        char[] charArray = p.toCharArray();
        Arrays.sort(charArray);
        p = new String(charArray);
        for (int i = 0; i < s.length() - p.length() + 1; i++) {
            String substring = s.substring(i, i + p.length());
            char[] charArray1 = substring.toCharArray();
            Arrays.sort(charArray1);
            substring = new String(charArray1);
            if (substring.equals(p)){
                list.add(i);
            }
        }
        return list;
    }
}
