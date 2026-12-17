import java.util.ArrayList;
import java.util.List;

public class ProblemNo3872 {
    public static void main(String[] args) {

        Solution solution = new ProblemNo3872().new Solution();
//        System.out.println(solution.longestArithmetic(new int[]{9, 7, 5, 10, 1}));
        System.out.println(solution.longestArithmetic(new int[]{1, 1, 2, 3}));

    }


    class Solution {
        public int longestArithmetic(int[] nums) {
            final int N = nums.length;

            int max = 0;

            int[][] pre = new int[N][2]; // len and diff
            int[][] suf = new int[N][2]; // len and diff

            pre[0][0] = 1;
            suf[N - 1][0] = 1;

            for (int first = 1, second = N - 2; first < N; first++, second--) {
                int preDiff = nums[first] - nums[first - 1];
                int sufDiff = nums[second + 1] - nums[second];

                // For Prefix
                if (first > 1 && pre[first - 1][1] == preDiff) pre[first][0] = pre[first - 1][0] + 1;
                else pre[first][0] = 2;

                pre[first][1] = preDiff;
                max = Math.max(max, pre[first][0]);

                // For Suffix
                if (second < N - 1 && suf[second + 1][1] == sufDiff) suf[second][0] = suf[second + 1][0] + 1;
                else suf[second][0] = 2;

                suf[second][1] = sufDiff;
            }

            if (max == N) return N;

            max += 1; // increasing it by 1 (curring one)

            for (int i = 1; i < N - 1; i++) {
                int diff = nums[i + 1] - nums[i - 1];

                if (diff % 2 != 0) continue;
                diff /= 2;

                if (pre[i - 1][1] == diff) max = Math.max(max, pre[i - 1][0] + 2);
                if (suf[i + 1][1] == diff) max = Math.max(max, suf[i + 1][0] + 2);
                if (pre[i - 1][1] == diff && suf[i + 1][1] == diff) max = Math.max(max, pre[i - 1][0] + suf[i + 1][0] + 1);
            }

            return max;
        }
    }

}
