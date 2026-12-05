import java.util.Stack;

public class ProblemNo3561 {
    public static void main(String[] args) {

        Solution a = new ProblemNo3561().new Solution();
        System.out.println(a.resultingString("abc"));

    }

    //with StringBuilder
    class Solution {
        public String resultingString(String s) {
            StringBuilder stack = new StringBuilder();

            for (char c : s.toCharArray()) {
                if (stack.isEmpty()) {
                    stack.append(c);
                    continue;
                }
                int n = stack.length();

                if (consecutive(stack.charAt(n - 1), c)) stack.deleteCharAt(n - 1);
                else stack.append(c);
            }

            return stack.toString();
        }

        private boolean consecutive(char a, char b) {
            int diff = Math.abs(a - b);
            return diff == 1 || diff == 25;
        }
    }

    // with stack
    class Solution_ {
        public String resultingString(String s) {
            Stack<Character> stack = new Stack<>();

            for (char c : s.toCharArray()) {
                if (stack.isEmpty()) {
                    stack.push(c);
                    continue;
                }

                int prevValA = (stack.peek() - 1 + 26) % 26;
                int prevValB = (stack.peek() + 1) % 26;

                int cur = c % 26;
                if (cur == prevValA || cur == prevValB) stack.pop();
                else stack.push(c);
            }

            StringBuilder res = new StringBuilder();
            while (!stack.isEmpty()) {
                res.insert(0, stack.pop());
            }

            return res.toString();
        }
    }

}
