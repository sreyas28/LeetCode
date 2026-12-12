import java.util.Arrays;

public class ProblemNo3732 {
    public static void main(String[] args) {
        Solution a = new ProblemNo3732().new Solution();
        System.out.println(a.maxProduct(new int[]{-100000,-100000,-100000}));
    }

    class Solution {
        public long maxProduct(int[] nums) {
            final int N = nums.length;

            long a = 0L, b = 0L;
            for (int num: nums){
                int abs = Math.abs(num);

                if (abs > a) {
                    if (a > b) b = a;
                    a = abs;
                }
                else if (abs > b) b = abs;
            }

            return a * b * 100000L;
        }
    }


    // First Intuition
    class Solution_ {
        public long maxProduct(int[] nums) {
            final int N = nums.length;
            Arrays.sort(nums); // O(nLogn)

            long A = (long) nums[0] * nums[N - 1] * (nums[0] < 0 ? -1 : 1) * 100000L;
            long B = (long) nums[N - 1] * nums[N-2] * 100000L;
            long C = (long) nums[0] * nums[1] * 100000L;

            return Math.max(A, Math.max(B, C));
        }
    }

}
