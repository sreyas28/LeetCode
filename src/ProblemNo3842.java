import java.util.*;

public class ProblemNo3842 {
    public static void main(String[] args) {

    }

    class Solution {
        public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
            Set<Integer> set = new TreeSet<>();

            for (int bulb : bulbs) {
                if (set.contains(bulb)) set.remove(bulb);
                else set.add(bulb);
            }

            return new ArrayList<>(set);
        }
    }

}
