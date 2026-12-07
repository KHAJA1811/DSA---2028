class Solution {
    public int[] runningSum(int[] nums) {
        int n = nums.length;
        int[] run_sum = new int[nums.length];
        run_sum[0] = nums[0];

        for(int i = 1; i < n; ++i){
            run_sum[i] = run_sum[i - 1] + nums[i];
        }
        return run_sum;
    }
}