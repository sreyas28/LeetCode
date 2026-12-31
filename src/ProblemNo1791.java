public class ProblemNo1791 {
    public static void main(String[] args) {

        int[][] edges = new int[][]{{1, 2}, {2, 3}, {4, 2}};

        Solution a = new ProblemNo1791().new Solution();
        System.out.println(a.findCenter(edges));

    }

    class Solution {
        public int findCenter(int[][] edges) {
            int[] a = edges[0], b = edges[1];

            if (a[0] == b[0] || a[0] == b[1]) return a[0];
            else return a[1];
        }
    }

}
