package Day3;

public class Question28 {
    public static class  Node {
        int val;
        Node next;

        Node(int x) {
            val = x;
            next = null;
        }
    }

    public static boolean hasCycle(Node head) {
        if (head == null)
            return false;

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Node head = new Node(3);
        head.next = new Node(2);
        head.next.next = new Node(0);
        head.next.next.next = new Node(-4);

        head.next.next.next.next = head.next;

        boolean ans = hasCycle(head);

        System.out.println(ans);
    }
}
