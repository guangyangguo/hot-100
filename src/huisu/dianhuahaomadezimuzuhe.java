package huisu;

import java.util.ArrayList;
import java.util.List;

public class dianhuahaomadezimuzuhe {

    public static void main(String[] args) {
        String digits = "23";
        List<String> list = letterCombinations(digits);
        System.out.println(list);
    }




    /*
    * 多看，理解回溯是怎样的一个过程
    * */
    public static List<String> letterCombinations(String digits){
        List<String> result = new ArrayList<>();

        // 处理边界情况
        if (digits == null || digits.length() == 0) {
            return result;
        }
        String[] map = new String[10];
        map[2] = "abc";
        map[3] = "def";
        map[4] = "ghi";
        map[5] = "jkl";
        map[6] = "mno";
        map[7] = "pqrs";
        map[8] = "tuv";
        map[9] = "wxyz";
        // 开始回溯
        backtrack(result, digits, map, 0, new StringBuilder());

        return result;
    }

    private static void backtrack(List<String> result, String digits, String[] map,
                                  int index, StringBuilder current) {
        // 递归终止条件：已经处理完所有数字
        if (index == digits.length()) {
            result.add(current.toString());
            return;
        }

        // 获取当前数字对应的字母
        int digit = digits.charAt(index) - '0';
        String letters = map[digit];

        // 遍历当前数字对应的所有字母
        for (int i = 0; i < letters.length(); i++) {
            char letter = letters.charAt(i);
            // 选择当前字母
            current.append(letter);
            // 递归处理下一个数字
            backtrack(result, digits, map, index + 1, current);
            // 撤销选择（回溯）
            current.deleteCharAt(current.length() - 1);
        }
    }
}
