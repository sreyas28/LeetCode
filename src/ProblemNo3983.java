public class ProblemNo3983 {
    public static void main(String[] args) {

        Solution a = new ProblemNo3983().new Solution();
        System.out.println(a.canMakeSubsequence("cat", "chat"));
        System.out.println(a.canMakeSubsequence("plane", "apple"));

    }

    class Solution {
        public boolean canMakeSubsequence(String s, String t) {
            final int N = s.length(), M = t.length();
            if (N > M) return false;

            int a = -1, b = -1;

            for (int i = 0; i < N; i++) {
                char c = s.charAt(i);

                while (b + 1 < M && t.charAt(b + 1) != c) b++;

                b = Math.min(a + 1, b + 1);

                while (a + 1 < M && t.charAt(a + 1) != c) a++;
                a += 1;

                System.out.println(a + " " + b + " " + c);

                if (b >= M) return false;
            }

            return true;
        }
    }

}
