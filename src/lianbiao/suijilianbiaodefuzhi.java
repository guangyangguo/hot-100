package lianbiao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class suijilianbiaodefuzhi {

    public static void main(String[] args) {
        System.out.println(11);
    }



    static class Node {
        int val;
        Node next;
        Node random;

        public Node(int val) {
            this.val = val;
            this.next = null;
            this.random = null;
        }
    }

    /*
    * 使用哈希表
    * */
    public static Node copyRandomList(Node head) {
        if (head == null){
            return null;
        }

        // 第一步：创建所有节点的副本，并建立原节点到新节点的映射
        Map<Node, Node> map = new HashMap<>();
        Node current = head;

        // 创建所有新节点
        while (current != null) {
            map.put(current, new Node(current.val));
            current = current.next;
        }

        // 第二步：设置新节点的next和random指针
        current = head;
        while (current != null) {
            Node newNode = map.get(current);
            newNode.next = map.get(current.next);    // 设置next指针
            newNode.random = map.get(current.random); // 设置random指针
            current = current.next;
        }

        return map.get(head);
    }



    /*
    * 原地复制法（空间复杂度更优）
    * */
    public static Node copyRandomList1(Node head) {
        if (head == null){
            return null;
        }

        // 第一步：在每个原节点后面插入其副本，即（7->7->13->13->11->11->10->10。。。。。。。。）
        Node current = head;
        while (current != null) {
            Node copy = new Node(current.val);
            copy.next = current.next;
            current.next = copy;
            current = copy.next;
        }

        // 第二步：设置副本节点的random指针
        current = head;
        while (current != null) {
            if (current.random != null) {
                current.next.random = current.random.next;
            }
            current = current.next.next;
        }

        // 第三步：分离原链表和副本链表
        current = head;
        Node newHead = head.next;
        Node copyCurrent = newHead;

        while (current != null) {
            current.next = current.next.next;
            if (copyCurrent.next != null) {
                copyCurrent.next = copyCurrent.next.next;
            }
            current = current.next;
            copyCurrent = copyCurrent.next;
        }

        return newHead;
    }

}
