public class LowestCommonAncestorOfABinaryTree3 {
    private static class Node {
        private final int val;
        private Node left;
        private Node right;
        private Node parent;

        Node(int val) {
            this.val = val;
        }

        void setLeft(Node child) {
            this.left = child;
            if (child != null) {
                child.parent = this;
            }
        }

        void setRight(Node child) {
            this.right = child;
            if (child != null) {
                child.parent = this;
            }
        }
    }

    public static void main(String[] args) {
        //          7
        //         / \
        //        5   6
        //       /   /
        //      3   4
        //     / \
        //    2   1

        Node seven = new Node(7);
        Node five = new Node(5);
        Node six = new Node(6);
        Node three = new Node(3);
        Node four = new Node(4);
        Node two = new Node(2);
        Node one = new Node(1);

        seven.setLeft(five);
        seven.setRight(six);
        five.setLeft(three);
        six.setLeft(four);
        three.setLeft(two);
        three.setRight(one);

        Node lca = lowestCommonAncestor(one, two);
        System.out.println(lca != null ? lca.val : "No common ancestor found");
    }

    private static Node lowestCommonAncestor(Node p, Node q) {
        if (p == null || q == null) {
            return null;
        }

        Node a = p;
        Node b = q;

        while (a != b) {
            a = (a == null) ? q : a.parent;
            b = (b == null) ? p : b.parent;
        }

        return a;
    }
}

// Time Complexity: O(h), where h is the height of the tree (O(n) worst-case)
// Space Complexity: O(1)