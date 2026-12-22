class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer>hm = new HashMap<>();
        for(int i = 0;i<nums.length;i++){
            int goal = target-nums[i];
            if(hm.containsKey(goal)){
                return new int[]{hm.get(goal),i};
            }
            hm.put(nums[i],i);
        }
        return new int[0];
        
    }
}
