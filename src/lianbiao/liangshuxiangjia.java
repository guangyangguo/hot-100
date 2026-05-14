package lianbiao;

import java.util.ArrayList;
import java.util.List;

public class liangshuxiangjia {

    public static void main(String[] args) {
        ListNode l1 = new ListNode(2,new ListNode(4,new ListNode(3)));
        ListNode l2 = new ListNode(5,new ListNode(6,new ListNode(4)));
//        ListNode l1 = new ListNode(9);
//        ListNode l2 = new ListNode(1,new ListNode(9,new ListNode(9,new ListNode(9,new ListNode(9,new ListNode(9,new ListNode(9)))))));
        addTwoNumbers(l1,l2);
    }


    public static class ListNode {
         int val;
         ListNode next;
         ListNode() {}
         ListNode(int val) { this.val = val; }
         ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }


    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummyHead = new ListNode(0);
        ListNode current = dummyHead;
        int carry = 0;

        while (l1 != null || l2 != null) {
            int x = (l1 != null) ? l1.val : 0;
            int y = (l2 != null) ? l2.val : 0;

            int sum = x + y + carry;
            carry = sum / 10;

            current.next = new ListNode(sum % 10);
            current = current.next;

            if (l1 != null){
                l1 = l1.next;
            }
            if (l2 != null){
                l2 = l2.next;
            }
        }

        if (carry > 0) {
            current.next = new ListNode(carry);
        }

        return dummyHead.next;
    }


    /*
    * 有用例会超int范围，long也不行，还是会超
    * */
    public static ListNode addTwoNumbers1(ListNode l1,ListNode l2){
        long len1 = 0;
        long len2 = 0;
        ListNode head1 = l1;
        ListNode head2 = l2;
        long sum1 = 0;
        long sum2 = 0;

        while (l1 != null){
            len1++;
            l1 = l1.next;
        }
        while (l2 != null){
            len2++;
            l2 = l2.next;
        }
        long cheng = 1;
        while (head1 != null){
            sum1 += head1.val * cheng;
            cheng *= 10;
            head1 = head1.next;
        }
        cheng = 1;
        while (head2 != null){
            sum2 += head2.val * cheng;
            cheng *= 10;
            head2 = head2.next;
        }
        long sum = sum1 + sum2;
        List<Long> list = new ArrayList<>();
        if (sum == 0){
            list.add(0L);
        }else {
            while (sum > 0){
                long num = sum % 10;
                list.add(num);
                sum /= 10;
            }
        }
        ListNode dummy = new ListNode();
        ListNode current = dummy;
        for (Long i : list) {
            current.next = new ListNode(i.intValue());
            current = current.next;
        }
        return dummy.next;
    }
}
