import java.util.Arrays;

public class ProblemNo2262 {
    public static void main(String[] args) {

    }

    class Solution {
        public long appealSum(String s) {
            final int N = s.length();
            long count = 0L;

            int[] last = new int[26];
            Arrays.fill(last, -1);

            for (int i = 0; i < N; i++) {
                int index = s.charAt(i) - 'a';
                count += (long) (i - last[index]) * (N - i);
                last[index] = i;
            }

            return count;
        }
    }

}
