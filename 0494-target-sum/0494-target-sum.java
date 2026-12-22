class Solution {
    public int findTargetSumWays(int[] nums, int target) {
    
        return helper(nums,0,0,target);
    }
    public int helper(int[] nums,int level,int sum,int target){
        if(level == nums.length)return sum == target ? 1 : 0;
        return helper(nums, level + 1,sum + nums[level],target) + helper(nums, level + 1,sum - nums[level],target);
    }
}