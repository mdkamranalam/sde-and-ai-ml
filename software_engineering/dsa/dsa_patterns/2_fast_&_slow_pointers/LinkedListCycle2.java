public class LinkedListCycle2 {
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(3);
        head.next = new ListNode(2);
        head.next.next = new ListNode(0);
        head.next.next.next = new ListNode(-4);
        head.next.next.next.next = head;

        System.out.println(detectCycle(head).val);
    }

    private static ListNode detectCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                ListNode n1 = slow;
                ListNode n2 = head;
                while (n1 != n2) {
                    n1 = n1.next;
                    n2 = n2.next;
                }

                return n1;
            }
        }
        return null;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
