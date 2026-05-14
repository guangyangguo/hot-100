package zhan;

import java.util.Stack;

public class zifuchuanjiema {

    public static void main(String[] args) {
//        System.out.println(decoderString("3[a]2[bc]"));
        System.out.println(decoderString("3[a2[c]]"));
    }



    /*
    * 能看懂，但有点绕，需要仔细琢磨，搞清楚每个变量的作用
    * */
    public static String decoderString(String s){
        // 数字栈，存储重复次数
        Stack<Integer> numStack = new Stack<>();
        // 字符串栈，存储已构建的字符串
        Stack<StringBuilder> strStack = new Stack<>();
        // 当前正在构建的字符串
        StringBuilder currentStr = new StringBuilder();
        // 当前正在解析的数字
        int currentNum = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch >= '0' && ch <= '9') {
                // 构建多位数字
                currentNum = currentNum * 10 + (ch - '0');
            } else if (ch == '[') {
                // 将当前数字和字符串入栈
                numStack.push(currentNum);
                strStack.push(currentStr);
                // 重置当前状态，准备处理新的嵌套层级
                currentNum = 0;
                currentStr = new StringBuilder();
            } else if (ch == ']') {
                // 弹出数字和字符串，完成当前层级的构建
                int repeatTimes = numStack.pop();
                StringBuilder prevStr = strStack.pop();

                // 将当前字符串重复指定次数
                StringBuilder repeatedStr = new StringBuilder();
                for (int j = 0; j < repeatTimes; j++) {
                    repeatedStr.append(currentStr);
                }

                // 将重复后的字符串追加到上一层级的字符串中
                currentStr = prevStr.append(repeatedStr);
            } else {
                // 普通字符直接追加
                currentStr.append(ch);
            }
        }

        return currentStr.toString();
    }
}
