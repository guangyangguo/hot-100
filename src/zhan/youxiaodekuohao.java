package zhan;

import java.util.Stack;

public class youxiaodekuohao {

    public static void main(String[] args) {
        String s1 = "([])";
        String s2 = "([)]";
        System.out.println(isValid(s1));
        System.out.println(isValid(s2));
    }


    /*
    * 括号匹配，栈的模拟，经典实现
    * */
    public static boolean isValid(String s){
        char[] chars = s.toCharArray();
        Stack<Character> stack = new Stack<>();
        for (char aChar : chars) {
            if (aChar == '(' || aChar == '[' || aChar == '{') {
                stack.push(aChar);
            } else if (aChar == ')' || aChar == ']' || aChar == '}') {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if ((aChar == ')' && top != '(') || (aChar == ']' && top != '[') || (aChar == '}' && top != '{')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
