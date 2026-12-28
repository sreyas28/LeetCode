import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ProblemNo3964 {
    public static void main(String[] args) {

        Solution a = new ProblemNo3964().new Solution();
        System.out.println(a.minLights(new int[]{0,0,0,2,0})); // 1
        System.out.println(a.minLights(new int[]{0,1,1,0,0,1})); // 0
        System.out.println(a.minLights(new int[]{0, 0, 1, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 1, 3, 3, 3})); // 3
        System.out.println(a.minLights(new int[]{0, 0, 0, 2, 0, 0, 0, 0, 0, 0,
                0, 0, 1, 0, 0, 0, 0, 0, 0, 0,
                3, 0, 1, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 2, 0, 0, 0, 0, 0, 0})); // 9

        int[] arr = new int[100000];
        System.out.println(a.minLights(arr)); // 33334
        arr[50000] = 100;
        System.out.println(a.minLights(arr)); // 33267
        Arrays.fill(arr, 100000);
        System.out.println(a.minLights(arr)); // 0

    }

    // a bit fast
    class Solution {
        public int minLights(int[] lights) {
            final int N = lights.length;

            int[] diffSum = new int[N];

            for (int i = 0; i < N; i++) {
                int k = lights[i];
                if (k == 0) continue;

                diffSum[Math.max(i - k, 0)] += k;
                if (i + k + 1 < N) diffSum[i + k + 1] -= k;
            }

            for (int i = 1; i < N; i++) diffSum[i] += diffSum[i - 1];

            int newBulb = 0, currCount = 0;

            for (int curr: diffSum) {
                if (curr == 0) currCount++;
                else {
                    newBulb += Math.ceilDiv(currCount, 3);
                    currCount = 0;
                }
            }

            newBulb += Math.ceilDiv(currCount, 3);

            return newBulb;
        }
    }

    // Slow but works, (Range)
    class Solution_ {
        public int minLights(int[] lights) {
            final int N = lights.length;

            List<int[]> ranges = new ArrayList<>();

            for (int i = 0; i < N; i++) {
                int k = lights[i];
                if (k == 0) continue;
                else if (k == N) return 0;
                ranges.add(new int[]{Math.max(0, i - k), Math.min(N - 1, i + k)});
            }

            ranges.sort((a, b) -> {
                if (a[0] != b[0]) return a[0] - b[0];
                else return b[1] - a[1];
            });

            int left = 0, right = 1;
            while (right < ranges.size()) {
                int[] leftRange = ranges.get(left);
                int[] rightRange = ranges.get(right);


                if (leftRange[0] <= rightRange[0] && rightRange[0] <= leftRange[1]) {
                    ranges.get(left)[1] = Math.max(leftRange[1], rightRange[1]);

                    ranges.remove(right); // consumed by left
                    continue;
                }

                left++;
                right++;
            }

            int prev = -1, count = 0;
            for (int[] range : ranges) {
                int diff = (range[0] - 1) - prev;

                count += Math.ceilDiv(diff, 3);
                prev = range[1];
            }

            count += Math.ceilDiv((N - 1) - prev, 3);


            return count;
        }
    }

}
