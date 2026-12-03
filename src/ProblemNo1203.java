import java.util.*;

public class ProblemNo1203 {
    public static void main(String[] args) {
//        int n = 8;
//        int m = 2;
//        int[] group = new int[]{-1, -1, 1, 0, 0, 1, 0, -1};
//        List<List<Integer>> beforeItems = new ArrayList<>(Arrays.asList(new ArrayList<Integer>(), new ArrayList<Integer>(List.of(6)), new ArrayList<Integer>(List.of(5)), new ArrayList<Integer>(List.of(6)), new ArrayList<Integer>(Arrays.asList(3, 6)), new ArrayList<Integer>(), new ArrayList<Integer>(), new ArrayList<Integer>()));

        int n = 8;
        int m = 2;
        int[] group = new int[]{-1, -1, 1, 0, 0, 1, 0, -1};
        List<List<Integer>> beforeItems = new ArrayList<>(Arrays.asList(new ArrayList<Integer>(), new ArrayList<Integer>(List.of(6)), new ArrayList<Integer>(List.of(5)), new ArrayList<Integer>(List.of(6)), new ArrayList<Integer>(List.of(3)), new ArrayList<Integer>(), new ArrayList<Integer>(List.of(4)), new ArrayList<Integer>()));

        Solution a = new ProblemNo1203().new Solution();
        System.out.println(Arrays.toString(a.sortItems(n, m, group, beforeItems)));

    }

    class Solution {
        public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
            for (int i = 0; i < n; i++) {
                if (group[i] == -1) group[i] = m++;
            }

            Map<Integer, List<Integer>> adjMatItem = new HashMap<>();
            Map<Integer, List<Integer>> adjMatGroup = new HashMap<>();

            int[][] inDegreeItems = new int[n][2]; // {index, count}
            int[][] inDegreeGroups = new int[m][2]; // {index, count}

            for (int i = 0; i < n; i++) inDegreeItems[i][0] = i;
            for (int i = 0; i < m; i++) inDegreeGroups[i][0] = i;

            for (int cur = 0; cur < beforeItems.size(); cur++) {
                int curGroup = group[cur];

                for (int item : beforeItems.get(cur)) {
                    inDegreeItems[cur][1]++;
                    adjMatItem.computeIfAbsent(item, k -> new ArrayList<>()).add(cur);

                    int tempGroup = group[item];
                    if (curGroup == tempGroup) continue;

                    adjMatGroup.computeIfAbsent(tempGroup, k -> new ArrayList<>()).add(curGroup);
                    inDegreeGroups[curGroup][1]++;
                }
            }

            Stack<Integer> itemsSequence = new Stack<>();
            Stack<Integer> groupSequence = new Stack<>();

            Arrays.sort(inDegreeItems, (a, b) -> a[1] - b[1]);
            Arrays.sort(inDegreeGroups, (a, b) -> a[1] - b[1]);

            int[] visited = new int[n];
            for (int[] c : inDegreeItems) {
                if (!dfs(itemsSequence, visited, c[0], adjMatItem)) return new int[]{};
            }

            visited = new int[m];
            for (int[] c : inDegreeGroups) {
                if (!dfs(groupSequence, visited, c[0], adjMatGroup)) return new int[]{};
            }

            Map<Integer, List<Integer>> tempResult = new LinkedHashMap<>();
            while (!groupSequence.isEmpty()) tempResult.put(groupSequence.pop(), new LinkedList<>());
            while (!itemsSequence.isEmpty()) {
                int cur = itemsSequence.pop();
                int groupId = group[cur];

                tempResult.get(groupId).add(cur);
            }

            int i = 0;
            int[] result = new int[n];
            for (List<Integer> cur : tempResult.values()) {
                for (int item : cur) result[i++] = item;
            }

            return result;
        }

        private boolean dfs(Stack<Integer> stack, int[] visited, int cur, Map<Integer, List<Integer>> adjMatItem) {
            if (visited[cur] == 2) return true;
            else if (visited[cur] == 1) return false;

            visited[cur]++;

            if (adjMatItem.containsKey(cur)) {
                for (int item : adjMatItem.get(cur)) {
                    if (!dfs(stack, visited, item, adjMatItem)) return false;
                }
            }

            visited[cur]++;
            stack.push(cur);

            return true;
        }

    }

}
