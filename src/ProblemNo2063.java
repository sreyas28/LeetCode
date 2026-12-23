public class ProblemNo2063 {
    public static void main(String[] args) {

    }

    class Solution {
        public long countVowels(String word) {
            final int N = word.length();
            long res = 0;

            for (int i = 0; i < N; i++) {
                char curr = word.charAt(i);
                if (curr == 'a' || curr == 'e' || curr == 'i' || curr == 'o' || curr == 'u') {
                    int rightSide = N - i - 1;

                    res += ((long) rightSide * i) + N;
                }
            }

            return res;
        }
    }

}
