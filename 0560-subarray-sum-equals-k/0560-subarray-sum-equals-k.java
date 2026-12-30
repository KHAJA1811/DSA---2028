class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int count = 0;
        int prefix_Sum = 0;
        for(int n : nums){
            prefix_Sum += n;

            if(map.containsKey(prefix_Sum - k)){
                count += map.get(prefix_Sum - k);
            }
            map.put(prefix_Sum, map.getOrDefault(prefix_Sum, 0) + 1);
        }
        return count;
    }
}