package Day3;

public class Question27 {
    public static class Node {
        int val;
        Node next;

        Node() {
        }

        Node(int val) {
            this.val = val;
        }

        Node(int val, Node next) {
            this.val = val;
            this.next = next;
        }
    }

    public static Node mergeTwoLists(Node list1, Node list2) {
        Node temp1 = list1;
        Node temp2 = list2;

        Node dummy = new Node(0);
        Node temp = dummy;

        while (temp1 != null && temp2 != null) {
            if (temp1.val <= temp2.val) {
                Node next = temp1.next;
                temp.next = temp1;

                temp = temp.next;
                temp1.next = null;
                temp1 = next;
            } else if (temp1.val > temp2.val) {
                Node next = temp2.next;
                temp.next = temp2;

                temp = temp.next;
                temp2.next = null;
                temp2 = next;
            }

        }

        if (temp1 == null && temp2 != null) {
            temp.next = temp2;
        } else {
            temp.next = temp1;
        }

        return dummy.next;
    }

    public static void main(String[] args) {
        Node list1 = new Node(1);
        list1.next = new Node(2);
        list1.next.next = new Node(4);

        Node list2 = new Node(1);
        list2.next = new Node(3);
        list2.next.next = new Node(4);

        Node head = mergeTwoLists(list1, list2);

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
    }
}
