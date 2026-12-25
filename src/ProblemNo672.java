public class ProblemNo672 {
    public static void main(String[] args) {

    }

    class Solution {
        public int flipLights(int n, int presses) {
            if (presses == 0) return 1;
            else if (presses == 1) return n == 1 ? 2 : n == 2 ? 3 : 4;
            else if (presses == 2) return n == 1 ? 2 : n == 2 ? 4 : 7;
            return  (n == 1) ? 2 : n == 2 ? 4 : 8;
        }
    }

}
