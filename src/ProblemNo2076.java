import java.util.*;

public class ProblemNo2076 {
    public static void main(String[] args) {

        Solution solution = new ProblemNo2076().new Solution();
        System.out.println(Arrays.toString(solution.friendRequests(5, new int[][]{{0, 1}, {1, 2}, {2, 3}}, new int[][]{{0, 4}, {1, 2}, {3, 1}, {3, 4}})));
//        System.out.println(Arrays.toString(solution.friendRequests(4, new int[][]{{3, 4}}, new int[][]{{1, 2}, {2, 3}, {1, 4}})));

    }

    class Solution {
        private int[] parent;

        public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
            parent = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;

            boolean[] answer = new boolean[requests.length];
            for (int i = 0; i < requests.length; i++) {
                int a = find(requests[i][0]), b = find(requests[i][1]);

                boolean ok = true;
                for (int[] restriction : restrictions) {
                    int xa = find(restriction[0]), xb = find(restriction[1]);
                    if ((xa == a && xb == b) || (xa == b && xb == a)) {
                        ok = false;
                        break;
                    }
                }

                if (ok) parent[a] = b;
                answer[i] = ok;
            }

            return answer;
        }

        private int find(int x){
            while(parent[x] != x){
                x = parent[x];
            }
            return x;
        }
    }


    // wrong solution as I cant propagate the restrictions
    class Solution_ {
        public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
            Map<Integer, Set<Integer>> restrictedConnections = new HashMap<>();

            for (int i = 1; i <= n; i++) restrictedConnections.put(i, new HashSet<>());

            for (int[] restriction : restrictions) {
                restrictedConnections.computeIfAbsent(restriction[0], x -> new HashSet<>()).add(restriction[1]);
                restrictedConnections.computeIfAbsent(restriction[1], x -> new HashSet<>()).add(restriction[0]);
            }

            boolean[] answer = new boolean[requests.length];
            for (int i = 0; i < requests.length; i++) {
                int[] request = requests[i];
                int a = request[0], b = request[1];

                if ((restrictedConnections.containsKey(a) && restrictedConnections.get(a).contains(b)) || (restrictedConnections.containsKey(b) && restrictedConnections.get(b).contains(a)))
                    continue;

                answer[i] = true;

                // a <---> b
                Set<Integer> aRestrictions = restrictedConnections.get(a);
                Set<Integer> bRestrictions = restrictedConnections.get(b);

                for (int aRes : aRestrictions) {
                    bRestrictions.add(aRes);
                    restrictedConnections.get(aRes).add(b);
                }

                for (int bRes : bRestrictions) {
                    aRestrictions.add(bRes);
                    restrictedConnections.get(bRes).add(a);
                }

                restrictedConnections.put(a, aRestrictions);
                restrictedConnections.put(b, bRestrictions);
            }


            return answer;
        }
    }

}
