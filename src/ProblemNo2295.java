import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class ProblemNo2295 {
    public static void main(String[] args) {

        Solution a = new ProblemNo2295().new Solution();
        System.out.println(Arrays.toString(a.arrayChange(new int[]{1, 2}, new int[][]{{1, 3}, {2, 1}, {3, 2}})));

    }

    class Solution {
        public int[] arrayChange(int[] nums, int[][] operations) {

            Map<Integer, Integer> valueIndex = new HashMap<>();
            for (int i = 0; i < nums.length; i++) valueIndex.put(nums[i], i);

            for (int[] operation : operations) {
                int key = operation[0], changeTo = operation[1];

                int index = valueIndex.get(key);
                valueIndex.remove(key);

                nums[index] = changeTo;
                valueIndex.put(changeTo, index);
            }

            return nums;
        }
    }

}
