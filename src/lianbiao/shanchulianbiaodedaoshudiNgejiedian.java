package lianbiao;

public class shanchulianbiaodedaoshudiNgejiedian {

    public static void main(String[] args) {
        ListNode l1 = new ListNode(1,new ListNode(2,new ListNode(3,new ListNode(4,new ListNode(5)))));
        ListNode listNode = removeNthFromEnd(l1, 2);
    }


    public static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public static ListNode removeNthFromEnd(ListNode head, int n) {
        int len = 0;
        ListNode node = head;
        ListNode res = head;
        while (head != null){
            len++;
            head = head.next;
        }
        int cha = len - n;
        ListNode pre = null;
        if (cha == 0){
            return res.next;
        }
        while (cha > 0){
            if (cha == 1){
                pre = node;
            }
            cha--;
            node = node.next;
        }
        pre.next = node.next;
        return res;
    }

}
