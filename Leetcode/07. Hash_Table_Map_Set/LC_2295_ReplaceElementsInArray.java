import java.util.HashMap;
import java.util.Map;

public class LC_2295_ReplaceElementsInArray {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++){
            map.put(nums[i], i);
        }

        int n = operations.length;
        for (int j = 0; j < n; j++){
            int a = operations[j][0];
            int b = operations[j][1];

            int idx = map.get(a);
            map.put(b, idx);
            nums[idx] = b;
        }

        return nums;
    }
}
