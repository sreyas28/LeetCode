import java.util.Arrays;

public class ProblemNo3500 {
    public static void main(String[] args) {

//        int[] nums = new int[]{3, 1, 4};
//        int[] cost = new int[]{4, 6, 6};
//        int k = 1;

        int[] nums = new int[]{4, 8, 5, 1, 14, 2, 2, 12, 1};
        int[] cost = new int[]{7, 2, 8, 4, 2, 2, 1, 1, 2};
        int k = 7;

        Solution a = new ProblemNo3500().new Solution();
        System.out.println(a.minimumCost(nums, cost, k));

    }

    class Solution {
        public long minimumCost(int[] nums, int[] cost, int k) {
            final int N = nums.length;

            long[] numsPrefix = prefixSum(nums);
            long[] costsPrefix = prefixSum(cost);

            long[] res = new long[N + 1];
            Arrays.fill(res, Long.MAX_VALUE);
            res[0] = 0;

            long totalCost = costsPrefix[N];

            for (int right = 0; right < N; right++) {

                for (int left = 0; left <= right; left++) {
                    long segmentCost = costsPrefix[right + 1] - costsPrefix[left];
                    long val = numsPrefix[right + 1] * segmentCost + k * (totalCost - costsPrefix[left]);
                    res[right + 1] = Math.min(res[right + 1], val + res[left]);
                }
            }

            return res[N];
        }

        private long[] prefixSum(int[] nums) {
            long[] prefixSum = new long[nums.length + 1];
            for (int i = 1; i <= nums.length; i++) prefixSum[i] = prefixSum[i - 1] + nums[i - 1];
            return prefixSum;
        }

    }

}
