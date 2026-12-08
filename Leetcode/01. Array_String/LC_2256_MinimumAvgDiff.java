import java.util.Arrays;

public class LC_2256_MinimumAvgDiff {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long totalSum = 0;
        for (int i: nums)
            totalSum += i;

        long leftSum = 0;
        long res = Integer.MAX_VALUE;
        int idx = 0;
        for (int i = 0; i < n; i++){
            leftSum += nums[i];
            long diff =(i < n - 1) ? Math.abs(leftSum/(i+1) - (totalSum - leftSum)/ (n -i -1)) : leftSum/(i+1);

            if (diff < res){
                res = diff;
                idx = i;
            }
        }

        return idx;
    }
}
