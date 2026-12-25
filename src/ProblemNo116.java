import java.util.LinkedList;
import java.util.Queue;

public class ProblemNo116 {
    public static void main(String[] args) {

    }

    class Node {
        public int val;
        public Node left;
        public Node right;
        public Node next;

        public Node() {}

        public Node(int val) {
            this.val = val;
        }

        public Node(int val, Node left, Node right, Node next) {
            this.val = val;
            this.left = left;
            this.right = right;
            this.next = next;
        }
    }

    class Solution {
        public Node connect(Node root) {
            if (root == null) return null;

            Queue<Node> queue = new LinkedList<>();
            queue.offer(root);

            while (!queue.isEmpty()) {
                Queue<Node> nextQueue = new LinkedList<>();

                Node prev = new Node();
                while (!queue.isEmpty()) {
                    Node node = queue.poll();

                    prev.next = node;
                    prev = prev.next;

                    if (node.left != null) {
                        nextQueue.offer(node.left);
                        nextQueue.offer(node.right);
                    } // as it is a perfect Binary Tree
                }

                prev.next = null;
                queue = nextQueue;
            }

            return root;
        }
    }

}
