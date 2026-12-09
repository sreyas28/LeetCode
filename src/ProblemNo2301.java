import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ProblemNo2301 {

    public static void main(String[] args) {

    }

    class Solution {
        public boolean matchReplacement(String s, String sub, char[][] mappings) {
            final int N = s.length(), M = sub.length();

            Map<Character, Set<Character>> canReplace = new HashMap<>();

            for (char[] c : mappings) {
                canReplace.computeIfAbsent(c[0], x -> new HashSet<>()).add(c[1]);
            }

            for (int i = 0; i < N - M + 1; i++) {
                for (int j = 0; j < M; j++) {
                    if (s.charAt(i + j) != sub.charAt(j) && !canReplace.getOrDefault(sub.charAt(j), new HashSet<>()).contains(s.charAt(i + j)))
                        break;
                    if (j == M - 1) return true;
                }
            }

            return false;
        }
    }

}
