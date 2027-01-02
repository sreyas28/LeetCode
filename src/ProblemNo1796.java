public class ProblemNo1796 {
    public static void main(String[] args) {

    }

    class Solution {
        public int secondHighest(String s) {
            int max = -1, secondMax = -1;

            for (char c : s.toCharArray()) {
                if (Character.isDigit(c)) {
                    int num = c - '0';

                    if (num == max) continue;
                    else if (num > max) {
                        secondMax = max;
                        max = num;
                    }
                    else if (num > secondMax) {
                        secondMax = num;
                    }
                }
            }
            return secondMax;
        }
    }

}
