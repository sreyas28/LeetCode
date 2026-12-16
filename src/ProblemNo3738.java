import java.util.ArrayList;
import java.util.List;

public class ProblemNo3738 {
    public static void main(String[] args) {

        Solution a = new ProblemNo3738().new Solution();
//        System.out.println(a.longestSubarray(new int[]{1, 2, 3, 4, 1, 2}));
        System.out.println(a.longestSubarray(new int[]{999999999, -999999999, 500000000, -500000000, 250000000, -250000000, 0, 999999999, -500000000}));

    }

    class Solution {

        static class Node {
            int start, end;
            int len;

            public Node(int start, int end) {
                this.start = start;
                this.end = end;
                this.len = end - start + 1;
            }

        }

        public int longestSubarray(int[] nums) {
            List<Node> nodes = new ArrayList<>();

            int maxLen = 0;
            int start = 0, end = 0, prev = Integer.MIN_VALUE;

            for (; end < nums.length; end++) {
                int curr = nums[end];

                if (curr < prev) {
                    nodes.add(new Node(start, end - 1));
                    start = end;

                    maxLen = Math.max(nodes.getLast().len + 1, maxLen);
                }

                prev = curr;
            }

            nodes.add(new Node(start, end - 1));
            maxLen = nodes.getLast().len == nums.length ? Math.max(nodes.getLast().len, maxLen) : Math.max(nodes.getLast().len + 1, maxLen);

            for (int i = 1; i < nodes.size(); i++) {
                if (nodes.get(i - 1).len == 1 || nodes.get(i).len == 1) continue;

                int leftSecondLast = nums[nodes.get(i - 1).end - 1];
                int leftLast = nums[nodes.get(i - 1).end];
                int leftLen = nodes.get(i - 1).len;

                int rightSecond = nums[nodes.get(i).start + 1];
                int rightFirst = nums[nodes.get(i).start];
                int rightLen = nodes.get(i).len;

                if (leftSecondLast <= rightFirst || leftLast <= rightSecond)
                    maxLen = Math.max(maxLen, leftLen + rightLen);
            }

            return maxLen;
        }
    }

}
