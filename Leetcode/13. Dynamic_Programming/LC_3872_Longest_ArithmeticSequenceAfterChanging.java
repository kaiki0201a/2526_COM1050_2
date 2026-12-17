import java.util.Arrays;

public class LC_3872_Longest_ArithmeticSequenceAfterChanging {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] pre = new int[n]; // Mang dai nhat ket thuc tai i
        int[] suf = new int[n]; // Mang dai nhat bat dau tai i
        Arrays.fill(pre, 2);
        Arrays.fill(suf, 2);

        for (int i = 0; i < n; i++){
            if (i - 2 >= 0 && nums[i] - nums[i-1] == nums[i-1] - nums[i-2]){
                pre[i] = pre[i-1] + 1;
            } else {
                pre[i] = 2;
            }
        }
        for (int i = n - 1; i >= 0; i--){
            if (i + 2 < n && nums[i+1] - nums[i] == nums[i+2] - nums[i+1]){
                suf[i] = suf[i+1] + 1;
            } else{
                suf[i] = 2;
            }
        }
        System.out.println(Arrays.toString(pre));
        System.out.println(Arrays.toString(suf));
        int res = 2;
        for (int i = 0; i < n; i++){
            if (i-1 >= 0)
                res = Math.max(res, pre[i-1]);
            if (i+1 < n)
                res = Math.max(res, suf[i+1]);

            if (i - 1 >= 0 && i + 1 < n && (nums[i-1] + nums[i+1]) % 2 == 0){
                int d = (nums[i+1] - nums[i-1]) / 2;
                // Check 3 cong sai d co bang nhau hay chua
                if (i - 2 >= 0 && i + 2 < n && nums[i-1] - nums[i-2] == nums[i+2] - nums[i+1] && nums[i-1] - nums[i-2] == d){
                    res = Math.max(res, pre[i-1] + suf[i+1]);
                } else if (i - 2 >= 0 && d == nums[i-1] - nums[i-2]){
                    res = Math.max(res, pre[i-1] + 1);
                } else if (i + 2 < n && d == nums[i+2] - nums[i+1])
                    res = Math.max(res, suf[i+1] + 1);
            }
        }

        return res + 1;
    }
}
