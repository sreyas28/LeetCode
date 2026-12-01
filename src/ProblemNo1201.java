public class ProblemNo1201 {
    public static void main(String[] args) {

        Solution a = new ProblemNo1201().new Solution();
        System.out.println(a.nthUglyNumber(3, 2, 3, 5));
        System.out.println(a.nthUglyNumber(4, 2, 3, 4));
        System.out.println(a.nthUglyNumber(5, 2, 11, 13));
    }

    class Solution {
        public int nthUglyNumber(int n, int a, int b, int c) {
            long[] lcm = LCM(a, b, c); // {ab, bc, ac, abc}

            long left = 1L, right = 2_000_000_000L;
            long ans = -1;

            while (left <= right) {
                long mid = left + (right - left) / 2;

                if (position(mid, a, b, c, lcm) >= n) {
                    ans = mid;
                    right = mid - 1;
                }
                else left = mid + 1;
            }

            return (int) ans;
        }

        private long GCD(long a, long b) {
            while (b != 0) {
                long temp = b;
                b = a % b;
                a = temp;
            }

            return a;
        }

        private long[] LCM(long a, long b, long c) {
            long lcmAB = a / GCD(a, b) * b;
            long lcmBC = b / GCD(b, c) * c;
            long lcmAC = c / GCD(c, a) * a;

            long lcmABC = lcmAB / GCD(lcmAB, c) * c;

            return new long[]{lcmAB, lcmBC, lcmAC, lcmABC};
        }

        private long position(long k, int a, int b, int c, long[] lcm) {
            return (k / a) + (k / b) + (k / c) - (k / lcm[0]) - (k / lcm[1]) - (k / lcm[2]) + (k / lcm[3]);
        }

    }

}
