class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count = 0;
        int current_count = 0;

        for(int i = 0; i < nums.length; i++) {
            if (nums[i] == 1){
                current_count ++;
                count = Math.max(count, current_count);
            } else {
                
                    current_count = 0;
                
            }
        }
        return count;
    }
}