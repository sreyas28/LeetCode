import java.util.*;

public class ProblemNo1992 {
    public static void main(String[] args) {

        Solution a = new ProblemNo1992().new Solution();
        System.out.println(Arrays.deepToString(a.findFarmland(new int[][]{{1, 0, 0}, {0, 1, 1}, {0, 1, 1}})));

    }

    class Solution {
        public int[][] findFarmland(int[][] land) {
            final int N = land.length, M = land[0].length;

            boolean[][] visited = new boolean[N][M];
            List<int[]> groups = new ArrayList<>();

            for (int i = 0; i < N; i++) {
                for (int j = 0; j < M; j++) {
                    if (visited[i][j] || land[i][j] == 0) continue;
                    int[] res = bfs(i, j, N, M, land, visited);
                    groups.add(res);
                }
            }

            int[][] result = new int[groups.size()][4];
            for (int i = 0; i < groups.size(); i++) result[i] = groups.get(i);

            return result;
        }


        private int[] bfs(int x, int y, int N, int M, int[][] land, boolean[][] visited) {
            final int[][] directions = {{0, 1}, {1, 0}};

            Queue<int[]> queue = new LinkedList<>();
            queue.offer(new int[]{x, y});
            visited[x][y] = true;

            int[] res = {x, y, x, y};
            while (!queue.isEmpty()) {
                int[] poll = queue.poll();

                for (int[] dir : directions) {
                    int nextX = poll[0] + dir[0];
                    int nextY = poll[1] + dir[1];

                    if (sanityCheck(nextX, nextY, N, M) && !visited[nextX][nextY] && land[nextX][nextY] == 1) {
                        queue.offer(new int[]{nextX, nextY});
                        visited[nextX][nextY] = true;

                        if (nextX > res[2]) res[2] = nextX;
                        if (nextY > res[3]) res[3] = nextY;
                    }
                }
            }

            return res;
        }

        private boolean sanityCheck(int x, int y, int N, int M) {
            return x >= 0 && y >= 0 && x < N && y < M;
        }

    }

}
