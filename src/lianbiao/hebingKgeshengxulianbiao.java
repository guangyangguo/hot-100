package lianbiao;

import java.util.ArrayList;
import java.util.List;

public class hebingKgeshengxulianbiao {

    public static void main(String[] args) {
        ListNode[] lists = new ListNode[]{
                new ListNode(1, new ListNode(4, new ListNode(5))),
                new ListNode(1, new ListNode(3, new ListNode(4))),
                new ListNode(2, new ListNode(6))
        };
        ListNode res = mergeKLists(lists);
        while (res != null){
            System.out.println(res.val);
            res = res.next;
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
    * 三指针解法，好理解，时间复杂度大
    * */
    public static ListNode mergeKLists(ListNode[] lists){
        ListNode result = new ListNode();
        ListNode res = result;
        if (lists.length == 0){
            return null;
        }
        //存储各个链表的头节点
        ListNode[] heads = new ListNode[lists.length];
        for (int i = 0; i < lists.length; i++) {
            ListNode node = lists[i];
            heads[i] = node;
        }
        // 多指针同时遍历
        while (true) {
            int minIndex = -1;
            int minValue = Integer.MAX_VALUE;

            for (int i = 0; i < heads.length; i++) {
                if (heads[i] != null && heads[i].val < minValue){
                    minValue = heads[i].val;
                    minIndex = i;
                }
            }

            if (minIndex == -1){
                break;
            }
            result.next = new ListNode(heads[minIndex].val);
            result = result.next;

            heads[minIndex] = heads[minIndex].next;
        }
        return res.next;
    }




    /*
    * 分治法，时间复杂度小,重点学习这个
    * 实际上就是将k个链表分成两个链表，然后分别合并，最后合并两个链表
    * */
    public static ListNode mergeKLists1(ListNode[] lists) {
        if (lists == null || lists.length == 0) {
            return null;
        }
        return mergeSort(lists, 0, lists.length - 1);
    }
    private static ListNode mergeSort(ListNode[] lists, int left, int right) {
        if (left == right) {
            return lists[left];
        }
        int mid = left + (right - left) / 2;
        ListNode l1 = mergeSort(lists, left, mid);
        ListNode l2 = mergeSort(lists, mid + 1, right);
        return mergeTwoLists(l1, l2);
    }
    private static ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        if (l1 == null){
            return l2;
        }
        if (l2 == null){
            return l1;
        }
        if (l1.val < l2.val) {
            l1.next = mergeTwoLists(l1.next, l2);
            return l1;
        } else {
            l2.next = mergeTwoLists(l1, l2.next);
            return l2;
        }
    }

}
