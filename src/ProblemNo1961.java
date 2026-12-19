public class ProblemNo1961 {
    public static void main(String[] args) {

    }

    class Solution {
        public boolean isPrefixString(String s, String[] words) {
            final int sLen = s.length();

            int size = 0;
            StringBuilder sb = new StringBuilder();
            for (String word : words) {
                sb.append(word);
                size += word.length();

                if (size > sLen) return false;
                else if (size == sLen) break;
            }

            return sb.toString().equals(s);
        }
    }

}
