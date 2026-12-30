class Solution {
    public void helper(List<List<Integer>> ans,ArrayList<Integer> sub,int i,int[] nums,int target,int k){
        if(sub.size() > k || target < 0){
            return;
        }
        if(target == 0){
            if(sub.size() == k){

            ans.add(new ArrayList<>(sub));
            }
            return;
        }
        if(i == nums.length)return;

        sub.add(nums[i]);
        helper(ans,sub,i + 1,nums,target - nums[i],k);
        sub.remove(sub.size()-1);
        helper(ans,sub,i + 1,nums,target,k);


    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> sub = new ArrayList<>();
        int[] nums = {1,2,3,4,5,6,7,8,9};
        helper(ans,sub,0,nums,n,k);
        return ans;
    }
}