public class ProblemNo3884 {
    public static void main(String[] args) {

    }

    class Solution {
        public int firstMatchingIndex(String s) {
            for (int i = 0; i < s.length()/2; i++){
                if (s.charAt(i) == s.charAt(s.length()-i-1)) return i;
            }

            if (s.length() % 2 != 0) return (s.length() / 2);
            return -1;
        }
    }

}
