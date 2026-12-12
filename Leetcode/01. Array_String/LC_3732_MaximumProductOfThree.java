public class LC_3732_MaximumProductOfThree {
    public long maxProduct(int[] nums) {
        long st1;
        long st2;

        if (Math.abs(nums[0]) > Math.abs(nums[1])){
            st1 = Math.abs(nums[0]);
            st2 = Math.abs(nums[1]);
        } else {
            st2 = Math.abs(nums[0]);
            st1 = Math.abs(nums[1]);
        }

        for (int j = 2; j < nums.length; j++) {
            int i = nums[j];
            if (Math.abs(i) > Math.abs(st1)){
                st2 = Math.abs(st1);
                st1 = Math.abs(i);
            } else if (Math.abs(i) > Math.abs(st2)){
                st2 = Math.abs(i);
            }
        }
        System.out.println(st1);
        System.out.println(st2);

        return st1 * st2 * 100000L;
    }
}
