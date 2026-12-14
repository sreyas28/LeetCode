public class ProblemNo2088 {
    public static void main(String[] args) {

        Solution a = new ProblemNo2088().new Solution();
        System.out.println(a.countPyramids(new int[][]{{1, 1, 1, 1, 0}, {1, 1, 1, 1, 1}, {1, 1, 1, 1, 1}, {0, 1, 0, 0, 1}}));

    }

    class Solution {
        public int countPyramids(int[][] grid) {
            final int N = grid.length, M = grid[0].length;
            int[][] dpNormal = new int[N][M];
            int[][] dpUpSideDown = new int[N][M];

            dpNormal[N - 1] = grid[N - 1];
            dpUpSideDown[0] = grid[0];

            int count = 0;

            for (int a = N - 2, b = 1; a >= 0; a--, b++) {
                for (int j = 0; j < M; j++) {
                    if (j == 0 || j == M - 1) {
                        dpNormal[a][j] = grid[a][j];
                        dpUpSideDown[b][j] = grid[b][j];
                        continue;
                    }

                    if (grid[a][j] == 1) {
                        int temp = Math.min(dpNormal[a + 1][j], Math.min(dpNormal[a + 1][j - 1], dpNormal[a + 1][j + 1]));
                        dpNormal[a][j] = temp + 1;

                        count += (dpNormal[a][j] - 1);
                    }

                    if (grid[b][j] == 1) {
                        int temp = Math.min(dpUpSideDown[b - 1][j], Math.min(dpUpSideDown[b - 1][j - 1], dpUpSideDown[b - 1][j + 1]));
                        dpUpSideDown[b][j] = temp + 1;

                        count += (dpUpSideDown[b][j] - 1);
                    }

                }
            }

            return count;
        }
    }

}
