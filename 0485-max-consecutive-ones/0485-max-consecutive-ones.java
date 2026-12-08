class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count = 0;
        int current_count = 0;

        for(int num : nums) {
            if (num == 1){
                current_count ++;
            } else {
                if(current_count > count){
                    count = current_count;
                }
                current_count = 0;
            }
        }
        return current_count > count ? current_count : count;
    }
}