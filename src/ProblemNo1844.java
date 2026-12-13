public class ProblemNo1844 {
    public static void main(String[] args) {

    }

    class Solution {
        public String replaceDigits(String s) {
            char[] chars = s.toCharArray();

            for (int i = 1; i < s.length(); i += 2) {
                chars[i] = (char) (chars[i - 1] + chars[i] - '0');
            }

            return new String(chars);
        }
    }

}
