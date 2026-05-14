package haxi;

import java.util.*;

public class zimuyiweici {
    public static void main(String[] args) {
        String[] str = {"eat", "tea", "tan", "ate", "nat", "bat"};
        List<List<String>> lists = groupAnagrams(str);
        lists.forEach(System.out::println);
    }



    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> mp = new HashMap<>();
        for (String str : strs) {
            // 正确地对字符串进行排序
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String sortedStr = new String(chars);

            // 将原始字符串添加到对应分组中
            if (!mp.containsKey(sortedStr)) {//因为排序后的字符串是固定的，所以将其作为key
                mp.put(sortedStr, new ArrayList<>());//这里是为没有出现的排序后的字符串创建一个空列表
            }
            mp.get(sortedStr).add(str);
        }
        // 返回所有分组
        return new ArrayList<>(mp.values());
    }



    /*
    * 用于判断两个字符串是否互为异位词
    * */
    public boolean isAnagram(String s1, String s2) {
        if (s1.length() != s2.length()) return false;
        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        return Arrays.equals(arr1, arr2);
    }
}
