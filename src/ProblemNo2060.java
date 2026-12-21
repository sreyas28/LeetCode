public class ProblemNo2060 {
    public static void main(String[] args) {

        Solution a = new ProblemNo2060().new Solution();
        System.out.println(a.possiblyEquals("internationalization", "i18n"));
        System.out.println(a.possiblyEquals("l123e", "44"));
        System.out.println(a.possiblyEquals("13", "76"));
    }

    class Solution {
        private String s1, s2;
        private int s1Len, s2Len;
        private boolean[][][] failed;

        public boolean possiblyEquals(String s1, String s2) {
            this.s1 = s1;
            this.s2 = s2;

            this.s1Len = s1.length();
            this.s2Len = s2.length();

            this.failed = new boolean[s1.length() + 1][s2.length() + 1][1999];

            return recursion(0, 0, 0);
        }

        /**
         *
         * @param i    index of s1
         * @param j    index of s2
         * @param diff it is the difference
         *             if diff > 0 then s1 is ahead
         *             if diff is < 0 then s2 is ahead
         *             if diff == 0 means they align
         * @return boolean
         */
        private boolean recursion(int i, int j, int diff) {
            if (i >= s1Len && j >= s2Len) return diff == 0;

            if (this.failed[i][j][diff + 999]) return false;

            if (i < s1Len && Character.isDigit(s1.charAt(i)) && diff <= 0) {
                int temp = 0;

                for (int k = i; k < s1.length(); k++) {
                    if (Character.isAlphabetic(s1.charAt(k))) break;

                    temp = temp * 10 + s1.charAt(k) - '0';
                    if (recursion(k + 1, j, diff + temp)) return true;
                }
            }
            else if (j < s2Len && Character.isDigit(s2.charAt(j)) && diff >= 0) {
                int temp = 0;

                for (int k = j; k < s2.length(); k++) {
                    if (Character.isAlphabetic(s2.charAt(k))) break;

                    temp = temp * 10 + s2.charAt(k) - '0';
                    if (recursion(i, k + 1, diff - temp)) return true;
                }
            }
            else if (i < s1Len && Character.isAlphabetic(s1.charAt(i)) && diff < 0) return recursion(i + 1, j, diff + 1);
            else if (j < s2Len && Character.isAlphabetic(s2.charAt(j)) && diff > 0) return recursion(i, j + 1, diff - 1);
            else if (i < s1Len && j < s2Len) {
                if (s1.charAt(i) == s2.charAt(j)) return recursion(i + 1, j + 1, diff);
            }

            this.failed[i][j][diff + 999] = true;
            return false;
        }
    }

    // TLE
    class Solution_ {
        public boolean possiblyEquals(String s1, String s2) {
            return recursion(s1, s2, 0, 0, 0, 0);
        }

        private boolean recursion(String s1, String s2, int i, int j, int prevS1, int prevS2) {
            if (i >= s1.length() && j >= s2.length()) return true;
            if (i >= s1.length() || j >= s2.length()) return false;

            boolean leftSideAlpha = Character.isAlphabetic(s1.charAt(i)) && prevS1 == 0;
            boolean rightSideAlpha = Character.isAlphabetic(s2.charAt(j)) && prevS2 == 0;

            // alphabet and alphabet
            if (leftSideAlpha && rightSideAlpha) {
                if (s1.charAt(i) == s2.charAt(j)) return recursion(s1, s2, i + 1, j + 1, prevS1, prevS2);
            }

            // alphabet and numeric
            else if (leftSideAlpha) {
                if (prevS2 != 0) {
                    prevS2 -= 1;
                    return recursion(s1, s2, i + 1, (prevS2 == 0 ? j + 1 : j), prevS1, prevS2);
                }

                int value = 0;
                for (int k = j; k < s2.length(); k++) {
                    if (Character.isAlphabetic(s2.charAt(k))) break;

                    value = value * 10 + s2.charAt(k) - '0';

                    if (recursion(s1, s2, i + 1, ((value - 1) == 0 ? k + 1 : k), prevS1, value - 1)) return true;
                }
            }

            //  numeric and alphabet
            else if (rightSideAlpha) {
                if (prevS1 != 0) {
                    prevS1 -= 1;
                    return recursion(s1, s2, (prevS1 == 0 ? i + 1 : i), j + 1, prevS1, prevS2);
                }

                int value = 0;
                for (int k = i; k < s1.length(); k++) {
                    if (Character.isAlphabetic(s1.charAt(k))) break;

                    value = value * 10 + s1.charAt(k) - '0';

                    if (recursion(s1, s2, ((value - 1) == 0 ? k + 1 : k), j + 1, value - 1, prevS2)) return true;
                }

            }

            // both numeric
            else {
                // both prev not Zero
                if (prevS1 != 0 && prevS2 != 0) {
                    int left = prevS1;
                    int right = prevS2;

                    if (left > right) {
                        left -= right;
                        right = 0;

                        return recursion(s1, s2, i, j + 1, left, right);
                    } else if (left < right) {
                        right -= left;
                        left = 0;
                        return recursion(s1, s2, i + 1, j, left, right);
                    } else return recursion(s1, s2, i + 1, j + 1, 0, 0);
                }

                // prevS1 is not Zero
                else if (prevS1 != 0) {
                    int value = 0;
                    for (int k = j; k < s2.length(); k++) {
                        if (Character.isAlphabetic(s2.charAt(k))) break;

                        value = value * 10 + s2.charAt(k) - '0';

                        if (prevS1 == value && recursion(s1, s2, i + 1, k + 1, 0, 0)) return true;
                        else if (prevS1 > value && recursion(s1, s2, i, k + 1, prevS1 - value, 0)) return true;
                        else if (prevS1 < value && recursion(s1, s2, i + 1, k, 0, value - prevS1)) return true;
                    }
                }

                // prevS2 is not Zero
                else if (prevS2 != 0) {
                    int value = 0;
                    for (int k = i; k < s1.length(); k++) {
                        if (Character.isAlphabetic(s1.charAt(k))) break;

                        value = value * 10 + s1.charAt(k) - '0';

                        if (prevS2 == value && recursion(s1, s2, k + 1, j + 1, 0, 0)) return true;
                        else if (prevS2 > value && recursion(s1, s2, k + 1, j, 0, prevS2 - value)) return true;
                        else if (prevS2 < value && recursion(s1, s2, k, j + 1, value - prevS2, 0)) return true;
                    }
                }

                // both zero
                else {
                    int valueOut = 0;
                    for (int kl = i; kl < s1.length(); kl++) {
                        if (Character.isAlphabetic(s1.charAt(kl))) break;
                        valueOut = valueOut * 10 + s1.charAt(kl) - '0';


                        int valueIn = 0;
                        for (int kr = j; kr < s2.length(); kr++) {
                            if (Character.isAlphabetic(s2.charAt(kr))) break;

                            valueIn = valueIn * 10 + s2.charAt(kr) - '0';

                            if (valueOut == valueIn && recursion(s1, s2, kl + 1, kr + 1, 0, 0)) return true;
                            else if (valueOut > valueIn && recursion(s1, s2, kl, kr + 1, valueOut - valueIn, 0))
                                return true;
                            else if (valueOut < valueIn && recursion(s1, s2, kl + 1, kr, 0, valueIn - valueOut))
                                return true;
                        }
                    }
                }
            }


            return false;
        }

    }
}
