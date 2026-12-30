class Solution {
    public void helper(List<List<Integer>> ans,ArrayList<Integer> ans2,int i,int[] nums,int target,int k){
        if(ans2.size() > k || target < 0){
            return;
        }
        if(target == 0){
            if(ans2.size() == k){

            ans.add(new ArrayList<>(ans2));
            }
            return;
        }
        if(i == nums.length)return;

        ans2.add(nums[i]);
        helper(ans,ans2,i + 1,nums,target - nums[i],k);
        ans2.remove(ans2.size()-1);
        helper(ans,ans2,i + 1,nums,target,k);


    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> ans2 = new ArrayList<>();
        int[] nums = {1,2,3,4,5,6,7,8,9};
        helper(ans,ans2,0,nums,n,k);
        return ans;
    }
}