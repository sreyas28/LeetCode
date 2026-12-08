public class ProblemNo2256 {
    public static void main(String[] args) {

        Solution a = new ProblemNo2256().new Solution();
        System.out.println(a.minimumAverageDifference(new int[]{2, 5, 3, 9, 5, 3}));
        System.out.println(a.minimumAverageDifference(new int[]{4, 2, 0}));

    }

    class Solution {
        public int minimumAverageDifference(int[] nums) {
            final int N = nums.length;

            long rightSum = 0, leftSum = 0;
            for (int i : nums) rightSum += i;

            int min = Integer.MAX_VALUE, index = 0;
            for (int i = 0; i < N; i++) {
                leftSum += nums[i];
                rightSum -= nums[i];

                long temp = Math.abs((leftSum / (i + 1)) - ((N - i - 1) == 0 ? 0 : (rightSum / (N - i - 1))));

                if (temp < min) {
                    min = (int) temp;
                    index = i;
                }
            }

            return index;
        }
    }

}
