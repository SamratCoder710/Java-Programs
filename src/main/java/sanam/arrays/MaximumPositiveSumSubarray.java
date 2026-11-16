package sanam.arrays;

import java.util.List;

public class MaximumPositiveSumSubarray {

    public static void main(String[] args) {
        List<Integer> nums = new java.util.ArrayList<>(java.util.Arrays.asList(4,-10));
        int l = 1;
        int r = 1;
        MaximumPositiveSumSubarray maximumPositiveSumSubarray = new MaximumPositiveSumSubarray();
        int result = maximumPositiveSumSubarray.minimumSumSubarray(nums, l, r);
        System.out.println(result); // Output: 4
    }

    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int n = nums.size();
        int res = Integer.MAX_VALUE;

        for (int len = l; len <= r; len++) {
            int sum = 0;
            for (int j = 0; j < n; j++) {
                sum += nums.get(j);
                if (j >= len) {
                    sum -= nums.get(j - len);
                }
                if (j >= len - 1 && sum > 0) {
                    res = Math.min(res, sum);
                }
            }
        }

        return res == Integer.MAX_VALUE ? -1 : res;
    }

    
}
