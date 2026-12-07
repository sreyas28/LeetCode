public class ProblemNo2086 {

    public static void main(String[] args) {

        Solution a = new ProblemNo2086().new Solution();
//        System.out.println(a.minimumBuckets(".HHH."));
//        System.out.println(a.minimumBuckets(".H.H."));
//        System.out.println(a.minimumBuckets("H..H"));
        System.out.println(a.minimumBuckets(".HH.H.H.H.."));

    }

    class Solution {
        public int minimumBuckets(String hamsters) {
            final int n = hamsters.length();

            int count = 0;
            char[] hams = hamsters.toCharArray();

            for (int i = 0; i < n; i++) {
                if (hams[i] == '.' || hams[i] == 'd' || (i - 1 >= 0 && hams[i - 1] == 'd')) continue;

                boolean leftEmpty = i - 1 >= 0 && hams[i - 1] == '.';
                boolean rightEmpty = i + 1 < n && hams[i + 1] == '.';

                if (!leftEmpty && !rightEmpty) return -1; // when we can't put a donut

                if (rightEmpty) hams[i + 1] = 'd';
                else hams[i - 1] = 'd';

                count++;
            }

            return count;
        }
    }

}
