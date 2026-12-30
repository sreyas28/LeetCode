import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class ProblemNo2053 {
    public static void main(String[] args) {

        String[] arr = new String[]{"d", "b", "c", "b", "c", "a"};
        int k = 2;

        Solution a = new ProblemNo2053().new Solution();
        System.out.println(a.kthDistinct(arr, k));

    }

    class Solution {
        public String kthDistinct(String[] arr, int k) {

            Set<String> unique = new LinkedHashSet<>(); // once
            Set<String> nonUnique = new HashSet<>(); // Lost in Wilderness ;)

            for (String str : arr) {
                if (nonUnique.contains(str)) continue;
                else if (unique.contains(str)) {
                    nonUnique.add(str);
                    unique.remove(str);
                } else unique.add(str);
            }

            if (k > unique.size()) return "";

            int i = 1;
            Iterator<String> iterator = unique.iterator();
            while (iterator.hasNext()) {
                if (i == k) return iterator.next();

                iterator.next();
                i++;
            }

            return "";
        }
    }

}
