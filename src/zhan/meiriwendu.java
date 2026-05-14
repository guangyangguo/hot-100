package zhan;

import java.util.Stack;

public class meiriwendu {

    public static void main(String[] args) {
        int[] temperatures = {73,74,75,71,69,72,76,73};
        int[] res = dailyTemperatures(temperatures);
        for (int i = 0; i < res.length; i++) {
            System.out.println(res[i]);
        }
    }




    public static int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> stack = new Stack<>(); // 存储索引，不是温度值
        int[] res = new int[temperatures.length];

        for (int i = 0; i < temperatures.length; i++) {
            // 当栈不为空且当前温度高于栈顶索引对应的温度时
            while (!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]) {
                int index = stack.pop();     // 弹出栈顶索引
                res[index] = i - index;      // 计算等待天数（当前索引-弹出索引）
            }
            stack.push(i);  // 将当前索引入栈
        }

        return res;
    }
}
