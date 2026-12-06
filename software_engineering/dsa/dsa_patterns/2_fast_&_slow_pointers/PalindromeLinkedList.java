public class PalindromeLinkedList {
    static class Node {
        int val;
        Node next;
        Node () {}
        Node (int val) {
            this.val = val;
        }
        Node (int val, Node next) {
            this.val = val;
            this.next = next;
        }
    };
    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(2);
        head.next.next.next = new Node(1);

        System.out.println(isPalindrome(head));
    }

    private static boolean isPalindrome(Node head) {
        if (head == null || head.next == null) {
            return true;
        }

        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        Node curr = slow.next;
        slow.next = null;
        Node prev = null;
        while (curr != null) {
            Node temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        while (prev != null) {
            if (prev.val != head.val) {
                return false;
            }
            prev = prev.next;
            head = head.next;
        }
        return true;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)