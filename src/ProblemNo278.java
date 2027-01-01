public class ProblemNo278 {
    public static void main(String[] args) {

        Solution a = new ProblemNo278().new Solution();
        System.out.println(a.firstBadVersion(100));

    }

    static class VersionControl {
        boolean isBadVersion(int version) {
            return version >= 65;
        }
    }

    public class Solution extends VersionControl {
        public int firstBadVersion(int n) {
            int left = 1, right = n;
            int result = 1;
            while (left <= right) {
                int mid = left + (right - left) / 2;

                if (isBadVersion(mid)) {
                    result = mid;
                    right = mid - 1;
                }
                else left = mid + 1;
            }

            return result;
        }
    }
}
