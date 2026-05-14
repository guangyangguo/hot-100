package huadongchuangkou;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class wuchongfuzifudezuichangzichuan {
    public static void main(String[] args) {
        String s = "abcabcbb";
        System.out.println(lengthOfLongestSubstring(s));
    }


    /*
    * 滑动窗口解法
    * */
    public static int lengthOfLongestSubstring(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        Map<Character, Integer> map = new HashMap<>();
        int left = 0;
        int maxLength = 0;
        //右窗口一点点增加，当有重复时，左窗口移动到重复字符的下一个位置
        for (int right = 0; right < s.length(); right++) {
            char currentChar = s.charAt(right);

            // 如果字符已存在且在当前窗口内，移动左指针
            if (map.containsKey(currentChar) && map.get(currentChar) >= left) {
                //map.get(currentChar)是重复字符的索引，移动到它的下一个位置
                left = map.get(currentChar) + 1;
            }
            //存放的是当前字符和它的索引(会覆盖掉之前的索引)
            map.put(currentChar, right);
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }




    /*
    * 利用set的去重特性解题(没用滑动窗口)
    * */
    public static int lengthOfLongestSubstring1(String s) {
        if (s.length() == 0){
            return 0;
        }
        Set<Character> set = new HashSet<>();
        int len = 0;
        int max = 1;
        int i = 0;
        int k = 0;
        for (; i < s.length(); i++) {
            set.add(s.charAt(i));
            len++;
            if (len == set.size()){
                max = Math.max(max,len);
            }else if(len > set.size()){
                k++;
                i = k - 1;
                set.clear();
                len = 0;
            }
        }
        return max;
    }
}
