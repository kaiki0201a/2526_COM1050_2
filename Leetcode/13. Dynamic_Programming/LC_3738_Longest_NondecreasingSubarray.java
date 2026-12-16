import java.sql.SQLOutput;
import java.util.Arrays;

public class LC_3738_Longest_NondecreasingSubarray {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n == 1)
            return 1;
        int[] pref = new int[n];
        int[] suff = new int[n];

        Arrays.fill(pref, 1);
        Arrays.fill(suff, 1);

        for (int i = 1; i < n; i++){
            if (nums[i] >= nums[i-1])
                pref[i] = pref[i-1] + 1;
        }

        // suff[i] là độ dài dãy con không giảm dài nhất BẮT ĐẦU tại i
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                suff[i] = suff[i + 1] + 1;
            }
        }
        System.out.println(Arrays.toString(pref));
        System.out.println(Arrays.toString(suff));

        int res = 1;
        for (int i = 0; i < n; i++){
            int cur = 0;
            if (i - 1 < 0 && i + 1 >= n)
                continue;
            if (i - 1 < 0) {
                cur = suff[i + 1];
                res = Math.max(res, cur);
                continue;
            }
            if (i + 1 >= n){
                cur = pref[i-1];
                res = Math.max(res, cur);
                continue;
            }

            if (nums[i-1] <= nums[i+1]){
                cur = pref[i-1] + suff[i+1];
                res = Math.max(res, cur);
            }
            res = Math.max(pref[i-1], res);
            res = Math.max(suff[i+1], res);
        }

        return res + 1;
    }
}
