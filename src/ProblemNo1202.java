import java.util.*;

public class ProblemNo1202 {
    public static void main(String[] args) {

        Solution a = new ProblemNo1202().new Solution();
        System.out.println(a.smallestStringWithSwaps("dcab", new ArrayList<>(Arrays.asList(new ArrayList<Integer>(Arrays.asList(0, 3)), new ArrayList<Integer>(Arrays.asList(1, 2)), new ArrayList<Integer>(Arrays.asList(0, 2))))));
        System.out.println(a.smallestStringWithSwaps("dcab", new ArrayList<>(Arrays.asList(new ArrayList<Integer>(Arrays.asList(0, 3)), new ArrayList<Integer>(Arrays.asList(1, 2))))));

    }

    // bfs one
    class Solution {

        public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
            final int sLen = s.length();

            Map<Integer, List<Integer>> adjMat = new HashMap<>();
            for (List<Integer> pair : pairs) {
                adjMat.computeIfAbsent(pair.get(0), k -> new ArrayList<>()).add(pair.get(1));
                adjMat.computeIfAbsent(pair.get(1), k -> new ArrayList<>()).add(pair.get(0));
            }

            StringBuilder sb = new StringBuilder();
            sb.setLength(sLen);

            boolean[] visited = new boolean[sLen];
            for (int i = 0; i < sLen; i++) {
                if (visited[i]) continue;

                List<Integer> indies = bfs(i, s, adjMat, visited);

                if (indies.isEmpty()) continue;
                indies.sort(Integer::compareTo);

                char[] characters = new char[indies.size()];
                for (int j = 0; j < indies.size(); j++) {
                    characters[j] = s.charAt(indies.get(j));
                }

                Arrays.sort(characters);

                for (int k = 0; k < indies.size(); k++) {
                    sb.setCharAt(indies.get(k), characters[k]);
                }
            }

            return sb.toString();
        }

        private List<Integer> bfs(int start, String s, Map<Integer, List<Integer>> adjMat, boolean[] visited) {
            List<Integer> indies = new ArrayList<>();
            Queue<Integer> queue = new ArrayDeque<>();
            queue.add(start);
            visited[start] = true;

            while (!queue.isEmpty()) {
                int curr = queue.poll();

                indies.add(curr);

                if (!adjMat.containsKey(curr)) continue;
                for (int next : adjMat.get(curr)) {
                    if (!visited[next]) {
                        visited[next] = true;
                        queue.add(next);
                    }
                }
            }

            return indies;
        }
    }

    // dfs one
    class Solution_ {

        static class Pair {
            List<Integer> indies;
            List<Character> characters;

            Pair() {
                indies = new ArrayList<>();
                characters = new ArrayList<>();
            }
        }

        public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
            final int sLen = s.length();

            Map<Integer, List<Integer>> adjMat = new HashMap<>();
            for (List<Integer> pair : pairs) {
                adjMat.computeIfAbsent(pair.get(0), k -> new ArrayList<>()).add(pair.get(1));
                adjMat.computeIfAbsent(pair.get(1), k -> new ArrayList<>()).add(pair.get(0));
            }

            StringBuilder sb = new StringBuilder();
            sb.setLength(sLen);

            boolean[] visited = new boolean[sLen];
            for (int i = 0; i < sLen; i++) {
                if (visited[i]) continue;

                Pair pair = new Pair();
                dfs(s, i, adjMat, visited, pair);

                if (pair.characters.isEmpty()) continue;

                pair.characters.sort(Character::compareTo);
                pair.indies.sort(Integer::compareTo);

                for (int k = 0; k < pair.indies.size(); k++) {
                    sb.setCharAt(pair.indies.get(k), pair.characters.get(k));
                }
            }

            return sb.toString();
        }

        private Pair bfs(int start, String s, Map<Integer, List<Integer>> adjMat, boolean[] visited) {
            Pair pair = new Pair();
            Queue<Integer> queue = new LinkedList<>();

            queue.add(start);

            while (!queue.isEmpty()) {
                int curr = queue.poll();

                visited[curr] = true;
                pair.indies.add(curr);
                pair.characters.add(s.charAt(curr));

                for (int next : adjMat.getOrDefault(curr, new ArrayList<>())) {
                    if (!visited[next]) queue.add(next);
                }
            }

            return pair;
        }

        private void dfs(String s, int curr, Map<Integer, List<Integer>> adjMat, boolean[] visited, Pair pair) {
            if (visited[curr]) return;

            visited[curr] = true;
            pair.indies.add(curr);
            pair.characters.add(s.charAt(curr));

            for (int next : adjMat.getOrDefault(curr, new ArrayList<>())) {
                if (!visited[next]) dfs(s, next, adjMat, visited, pair);
            }
        }
    }

}
