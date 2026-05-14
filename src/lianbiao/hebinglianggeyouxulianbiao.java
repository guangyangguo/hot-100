package lianbiao;

public class hebinglianggeyouxulianbiao {
    public static void main(String[] args) {
        ListNode list1 = new ListNode(1);
        list1.next = new ListNode(2);
        list1.next.next = new ListNode(4);
        ListNode list2 = new ListNode(1);
        list2.next = new ListNode(3);
        list2.next.next = new ListNode(4);
        ListNode res = mergeTwoListsRecursive(list1, list2);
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
    * 递归解法，用时短，多理解递归的过程，重点学习这个过程
    * */
    public static ListNode mergeTwoListsRecursive(ListNode list1, ListNode list2) {
        // 基础情况
        if (list1 == null) return list2;
        if (list2 == null) return list1;

        // 递归情况
        if (list1.val <= list2.val) {
            list1.next = mergeTwoListsRecursive(list1.next, list2);
            return list1;
        } else {
            list2.next = mergeTwoListsRecursive(list1, list2.next);
            return list2;
        }
    }





    /*
    * 创新新链表来进行合并
    * 时间复杂度O(m+n)，空间复杂度O(1)
    * */
    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null && list2 == null) {
            return null;
        }
        if (list1 == null) {
            return list2;
        }
        if (list2 == null) {
            return list1;
        }
        ListNode res = new ListNode();
        ListNode head = res;
        while (list1 != null && list2 != null){
            if (list1.val < list2.val){
                head.next = list1;
                list1 = list1.next;
            }else {
                head.next = list2;
                list2 = list2.next;
            }
            head = head.next;
        }
        if (list1 == null){
            head.next = list2;
        }else {
            head.next = list1;
        }
        return res.next;
    }
}
