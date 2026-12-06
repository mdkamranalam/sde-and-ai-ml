public class SplitALinkedListIntoTwoHalves {
    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Java has no built-in Pair in java.util, so define a lightweight record (Java 16+)
    record Pair<F, S>(F first, S second) {}

    public static void main(String[] args) {
        Node head = new Node(3);
        head.next = new Node(2);
        head.next.next = new Node(0);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);
        head.next.next.next.next.next = head; // Make the list circular

        Pair<Node, Node> halves = splitList(head);
        System.out.print("First half: ");
        printCircularList(halves.first());
        System.out.print("Second half: ");
        printCircularList(halves.second());
    }

    private static Pair<Node, Node> splitList(Node head) {
        if (head == null || head.next == head) {
            return new Pair<>(head, null);
        }

        Node slow = head;
        Node fast = head.next;
        while (fast != head && fast.next != head) {
            slow = slow.next;
            fast = fast.next;

            if (fast.next != head) {
                fast = fast.next;
            }
        }

        fast.next = slow.next;
        slow.next = head;

        return new Pair<>(head, fast.next);
    }

    private static void printCircularList(Node head) {
        if (head == null) {
            System.out.println("empty");
            return;
        }
        Node curr = head;
        do {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        } while (curr != head);
        System.out.println("(back to " + head.data + ")");
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
