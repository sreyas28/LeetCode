import java.util.Arrays;

public class ProblemNo3545 {

    public static void main(String[] args) {

        Solution a = new ProblemNo3545().new Solution();
        System.out.println(a.minDeletion("abc", 2));

    }

    class Solution {
        public int minDeletion(String s, int k) {
            int[] aplha = new int[26];
            for (char c : s.toCharArray()) aplha[c - 'a']++;

            Arrays.sort(aplha);
            int removed = 0;

            for (int i = 26 - k - 1; i >= 0; i--) {
                int temp = aplha[i];
                if (temp > 0) removed += temp;

                else break;
            }

            return removed;
        }
    }

}
