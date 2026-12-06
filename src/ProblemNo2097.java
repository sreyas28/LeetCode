import java.util.*;

public class ProblemNo2097 {
    public static void main(String[] args) {

        Solution a = new ProblemNo2097().new Solution();
//        System.out.println(Arrays.deepToString(a.validArrangement(new int[][]{{5, 1}, {4, 5}, {11, 9}, {9, 4}})));
//        System.out.println(Arrays.deepToString(a.validArrangement(new int[][]{{1, 2}, {1, 3}, {2, 1}})));
//        System.out.println(Arrays.deepToString(a.validArrangement(new int[][]{{5, 1}, {1, 2}, {2, 1}, {1, 3}, {3, 1}, {1, 4}, {4, 1}, {1, 6}, {6, 1}})));
        System.out.println(Arrays.deepToString(a.validArrangement(new int[][]{{1, 3}, {3, 2}, {2, 1}})));

    }

    class Solution {
        public int[][] validArrangement(int[][] pairs) {
            Map<Integer, Stack<Integer>> directionalConnections = new HashMap<>();
            Map<Integer, Integer> starters = new HashMap<>();

            for (int[] pair : pairs) {
                directionalConnections.computeIfAbsent(pair[0], x -> new Stack<>()).push(pair[1]);

                starters.merge(pair[0], +1, Integer::sum);
                starters.merge(pair[1], -1, Integer::sum);

                if (starters.get(pair[0]) == 0)
                    starters.remove(pair[0]);
                if (starters.get(pair[1]) == 0)
                    starters.remove(pair[1]);
            }

            int start = pairs[0][0];
            for (int key : starters.keySet()) {
                if (starters.get(key) != 1)
                    continue;
                start = key;
                break;
            }

            Stack<Integer> stack = new Stack<>();
            stack.push(start);

            List<Integer> tempList = new ArrayList<>();
            while (!stack.isEmpty()) {
                int peek = stack.peek();

                if (!directionalConnections.getOrDefault(peek, new Stack<>()).isEmpty()) {
                    stack.add(directionalConnections.get(peek).pop());
                } else
                    tempList.add(stack.pop());
            }

            int[][] result = new int[pairs.length][2];
            for (int i = 0; i < pairs.length; i++) {
                result[i][0] = tempList.getLast();
                tempList.removeLast();
                result[i][1] = tempList.getLast();
            }

            return result;
        }
    }
}