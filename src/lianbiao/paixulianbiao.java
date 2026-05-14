package lianbiao;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class paixulianbiao {

    public static void main(String[] args) {
        ListNode head = new ListNode(4,new ListNode(2,new ListNode(1,new ListNode(3))));
        sortList(head);
        while (head != null) {
            System.out.println(head.val);
            head = head.next;
        }
    }


    public static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }


    /*
    * 存储元素，重新构建链表,该题主要看空间复杂度，O(n)对应简单难度
    * */
    public static ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode node1 = head;
        ListNode node2 = head;
        ListNode res = head;
        int len = 0;
        while (node1 != null) {
            node1 = node1.next;
            len++;
        }
        int[] nums = new int[len];
        int index = 0;
        while (node2 != null) {
            nums[index] = node2.val;
            node2 = node2.next;
            index++;
        }
        Arrays.sort(nums);
        for (int i = 0; i < len; i++) {
            head.val = nums[i];
            head = head.next;
        }
        return res;
    }





    /*
    * 归并排序，空间复杂度O(nlogn)，对应中等难度
    * */
    public static ListNode sortList1(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        // 分割链表
        ListNode mid = getMid(head);
        ListNode left = sortList1(head);
        ListNode right = sortList1(mid);

        // 合并有序链表
        return merge(left, right);
    }

    // 获取链表中点，并分割链表
    private static ListNode getMid(ListNode head) {
        ListNode midPrev = null;
        while (head != null && head.next != null) {
            midPrev = (midPrev == null) ? head : midPrev.next;
            head = head.next.next;
        }
        ListNode mid = midPrev.next;
        midPrev.next = null;
        return mid;
    }

    // 合并两个有序链表
    private static ListNode merge(ListNode list1, ListNode list2) {
        ListNode dummyHead = new ListNode(0);
        ListNode tail = dummyHead;

        while (list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                tail.next = list1;
                list1 = list1.next;
            } else {
                tail.next = list2;
                list2 = list2.next;
            }
            tail = tail.next;
        }

        tail.next = (list1 != null) ? list1 : list2;
        return dummyHead.next;
    }
}
