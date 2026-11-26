package Day3;

public class Question30 {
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

    public static Node reverse(Node head) {
        if (head == null || head.next == null) {
            return head;
        }

        Node currNode = head.next;
        Node prevNode = head;

        while (currNode != null) {
            Node nextNode = currNode.next;
            currNode.next = prevNode;

            prevNode = currNode;
            currNode = nextNode;
        }

        head.next = null;
        head = prevNode;

        return head;

    }

    public static Node addTwoNumbers(Node l1, Node l2) {
        // l1 = reverse(l1);
        // l2 = reverse(l2);

        Node dummy = new Node(0);
        Node tail = dummy;
        int carry = 0;

        Node p1 = l1;
        Node p2 = l2;

        while (p1 != null || p2 != null || carry != 0) {
            int dig1 = (p1 != null) ? p1.val : 0;
            int dig2 = (p2 != null) ? p2.val : 0;

            int sum = dig1 + dig2 + carry;

            int dig = sum % 10;
            carry = sum / 10;

            tail.next = new Node(dig);
            tail = tail.next;

            if (p1 != null)
                p1 = p1.next;
            if (p2 != null)
                p2 = p2.next;
        }

        return dummy.next;

    }

    public static void main(String[] args) {
        Node l1 = new Node(2);
        l1.next = new Node(4);
        l1.next.next = new Node(3);

        Node l2 = new Node(5);
        l2.next = new Node(6);
        l2.next.next = new Node(4);

        Node ans = addTwoNumbers(l1, l2);

        Node temp = ans;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
    }
}
