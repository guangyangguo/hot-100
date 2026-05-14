package zhan;

import java.util.Stack;

public class MinStack {

    private Stack<Integer> stack;

    private Stack<Integer> minStack;

    /*
    * 题目要求在常数时间中获取栈中的最小值
    * stack存储主要数据
    * minStack存储stack中的最小值
    * */
    public MinStack() {
        stack = new Stack<>();
        minStack = new Stack<>();
    }

    public void push(int val) {
        stack.push(val);
        // 如果辅助栈为空，或者当前值小于等于辅助栈顶元素，则压入当前值
        // 否则压入辅助栈顶元素（保持最小值）
        if (minStack.isEmpty() || val <= minStack.peek()) {
            minStack.push(val);
        } else {
            //保持两个栈的长度一致
            minStack.push(minStack.peek());
        }
    }

    public void pop() {
        // 同时弹出两个栈的栈顶元素
        if (!stack.isEmpty()) {
            stack.pop();
            minStack.pop();
        }
    }

    public int top() {
        // 返回主栈的栈顶元素
        return stack.peek();
    }

    public int getMin() {
        // 返回辅助栈的栈顶元素，即当前栈中的最小值
        return minStack.peek();
    }


}
