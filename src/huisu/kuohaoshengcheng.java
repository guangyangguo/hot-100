package huisu;

import java.util.ArrayList;
import java.util.List;

public class kuohaoshengcheng {

    public static void main(String[] args) {
        List<String> strings = generateParenthesis(3);
        System.out.println(strings);
    }




    /*
        标准解法
      * 约束条件
        需要生成 n 对括号，即总共 2*n 个字符
        左括号 ( 和右括号 ) 的数量都必须等于 n
        在任意位置，已使用的右括号数量不能超过左括号数量
        回溯策略
        使用递归的方式逐个添加括号
        维护当前已使用的左括号数和右括号数
        当左括号数量小于 n 时，可以继续添加左括号
        当右括号数量小于左括号数量时，可以添加右括号
        终止条件
        当字符串长度达到 2*n 时，得到一个有效组合
    * */
    public static List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        int open = 0;
        int close = 0;
        StringBuilder current = new StringBuilder();
        backtrack(result, current, open, close, n);
        return result;
    }


    private static void backtrack(List<String> result, StringBuilder current, int open, int close, int n) {
        // 递归终止条件：当字符串长度等于2*n时，说明已经生成完整的括号序列
        if (current.length() == 2 * n) {
            result.add(current.toString());
            return;
        }

        // 如果左括号数量小于n，可以添加左括号
        if (open < n) {
            current.append('(');
            backtrack(result, current, open + 1, close, n);
            current.deleteCharAt(current.length() - 1); // 回溯，撤销选择
        }

        // 如果右括号数量小于左括号数量，可以添加右括号
        if (close < open) {
            current.append(')');
            backtrack(result, current, open, close + 1, n);
            current.deleteCharAt(current.length() - 1); // 回溯，撤销选择
        }
    }


}
