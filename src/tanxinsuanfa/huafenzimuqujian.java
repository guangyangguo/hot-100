package tanxinsuanfa;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class huafenzimuqujian {

    public static void main(String[] args) {
        String s = "ababcbacadefegdehijhklij";
        String s1 = "eccbbbbdec";
        String s2 = "qiejxqfnqceocmy";
        List<Integer> list = partitionLabels(s2);
        System.out.println(list.toString());
    }


    /**
     * 贪心算法解法：
     * 1. 首先遍历字符串，记录每个字符最后出现的位置
     * 2. 再次遍历字符串，维护当前分区的起始和结束位置
     * 3. 当遍历到当前分区的结束位置时，将该分区长度加入结果集
     */
    public static List<Integer> partitionLabels(String s){
        // 记录每个字符最后出现的位置
        int[] last = new int[26];
        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }

        List<Integer> result = new ArrayList<>();
        int start = 0;
        int end = 0;

        for (int i = 0; i < s.length(); i++) {
            // 更新当前区间的结束位置为已遍历字符的最远位置
            end = Math.max(end, last[s.charAt(i) - 'a']);

            // 如果当前位置等于结束位置，说明找到了一个分区
            if (i == end) {
                result.add(end - start + 1);
                start = end + 1;
            }
        }

        return result;
    }




    /*
    * 我的想法：有点暴力的味道
    * 1.先取第一个字母(start)，然后去寻找这个字母的最后一个的位置(从后往前)，假设为tempend
    * 2.将从start到tempend的所有字符加入set
    * 3.从末尾开始找到第一个set中的字符，假设为newtempend
    * 4.再判断从newtempend到tempend之间的字符是否都在set中，如果都在，则newtempend即为end，          如果有新的字符出现(set中没有的),则需要将newtempend更新为tempend,然后重复2，3
    *                                                                                       4.1主要是因为类似这个用例"qiejxqfnqceocmy"
    * 5.获取从start到end的长度，加入res，将end+1作为新的start，递归调用该函数，直到扫描完整个字符串
    * */
    public static List<Integer> partitionLabels1(String s){
        List<Integer> res = new ArrayList<>();
        if (s == null || s.isEmpty()){
            return res;
        }
        if (s.length() == 1){
            res.add(1);
            return res;
        }
        boolean find = false;
        int end = 0;
        int start = 0;
        int temp = 0;
        Set<Character> set = new HashSet<>();
        char c = s.charAt(start);
        for (int i = s.length()-1; i >= 0; i--) {
            if (s.charAt(i) == c){
                temp = i;
                break;
            }
        }
        for (int i = 0; i <= temp; i++) {
            set.add(s.charAt(i));
        }
        // 从后往前扫描，寻找set中字符的最远位置
        for (int i = s.length() - 1; i > temp; i--) {
            if (set.contains(s.charAt(i))){
                end = i;
                find = true;

                // 关键修改：将新发现的区间中的字符加入set
                for (int j = temp + 1; j <= i; j++) {
                    set.add(s.charAt(j));
                }
                // 继续向后扫描，看是否还有需要扩展的字符
                for (int k = i + 1; k < s.length(); k++) {
                    if (set.contains(s.charAt(k))) {
                        // 如果有，更新end并继续添加新字符
                        if (k > end) {
                            // 将新加入的字符添加到set中
                            for (int m = end + 1; m <= k; m++) {
                                set.add(s.charAt(m));
                            }
                            end = k;
                        }
                    }
                }
                break;
            }
        }
        if (!find){
            end = temp;
        }
        int len = end - start + 1;
        res.add(len);
        if (end + 1 < s.length()){
            List<Integer> list = partitionLabels(s.substring(end + 1));
            res.addAll(list);
        }
        return res;
    }
}
