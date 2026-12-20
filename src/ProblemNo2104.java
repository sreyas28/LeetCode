public class ProblemNo2104 {
    public static void main(String[] args) {

    }

    class Solution {
        public long subArrayRanges(int[] nums) {
            final int N = nums.length;
            long count = 0;

            for (int i = 0; i < N; i++) {
                int min = nums[i], max = nums[i];

                for  (int j = i + 1; j < N; j++) {
                    max = Math.max(max, nums[j]);
                    min = Math.min(min, nums[j]);

                    count += (max - min);
                }
            }

            return count;
        }
    }

}
