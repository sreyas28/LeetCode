import java.util.*;

public class ProblemNo3530 {

    public static void main(String[] args) {

//        int n = 3;
//        int[][] edges = new int[][]{{0, 1}, {0, 2}};
//        int[] score = new int[]{1, 6, 3};

        int n = 5;
        int[][] edges = {{1, 2}, {0, 3}, {1, 4}, {2, 3}, {1, 3}};
        int[] score = {50913, 47946, 97391, 27488, 69147};

        Solution a = new ProblemNo3530().new Solution();
        System.out.println(a.maxProfit(n, edges, score));

    }

    class Solution {

        private int n;
        private int[] score;
        private Map<Integer, List<Integer>> graph;
        private int[] memo;

        public int maxProfit(int n, int[][] edges, int[] score) {
            this.n = n;
            this.score = score;
            this.graph = new HashMap<>();
            this.memo = new int[(int) Math.pow(2,n)];

            Arrays.fill(memo, -1);

            int[] indegrees = new int[n];

            for (int[] edge : edges) {
                indegrees[edge[1]]++;
                graph.computeIfAbsent(edge[0], k -> new ArrayList<>()).add(edge[1]);
            }

            return recursion(0, 1, indegrees);
        }

        private int recursion(int mask, int index, int[] indegrees) {
            int value = 0;

            if (this.memo[mask] != -1) return this.memo[mask];

            for (int i = 0; i < n; i++) {
                int temp = 0;

                if ((mask & (1 << i)) == 0 && indegrees[i] == 0) {
                    mask |= 1 << i; // SET

                    if (this.graph.containsKey(i)){
                        for (int k : this.graph.get(i)) indegrees[k]--;
                    }

                    temp += (index * score[i]);
                    temp += recursion(mask, index + 1, indegrees);

                    if (this.graph.containsKey(i)){
                        for (int k : this.graph.get(i)) indegrees[k]++;
                    }
                    mask &= ~(1 << i); // UN-SET
                }

                value = Math.max(value, temp);
            }

            this.memo[mask] = value;
            return value;
        }

    }

    // Wrong Method altogether :(
    class Solution__ {
        public int maxProfit(int n, int[][] edges, int[] score) {
            Set<Integer> inDegree = new HashSet<>();
            for (int i = 0; i < n; i++) inDegree.add(i);

            HashMap<Integer, List<Integer>> graph = new HashMap<>();
            for (int[] edge : edges) {
                inDegree.remove(edge[1]);
                graph.computeIfAbsent(edge[0], k -> new ArrayList<>()).add(edge[1]);
            }

            int index = 1, res = 0;
            boolean[] visited = new boolean[n];

            // {node, score}
            PriorityQueue<int[]> pq = new PriorityQueue<>((x, y) -> x[1] - y[1]);
            for (int start : inDegree) {
                pq.offer(new int[]{start, score[start]});
                visited[start] = true;
            }

            while (!pq.isEmpty()) {
                int[] curr = pq.poll();
                System.out.print(curr[0] + " ");

                for (int next : graph.getOrDefault(curr[0], Collections.emptyList())) {
                    if (visited[next]) continue;

                    pq.offer(new int[]{next, score[next]});
                    visited[next] = true;
                }

                res += (curr[1] * index++);
            }

            return res;
        }
    }

}
