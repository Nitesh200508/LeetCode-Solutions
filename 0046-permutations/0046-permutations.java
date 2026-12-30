class Solution {
    public void helper(int[] nums,List<List<Integer>> ans,List<Integer> sub,boolean[] check){
        if(sub.size() == nums.length){
            ans.add(new ArrayList<>(sub));
            return;
        }
        for(int i = 0;i < nums.length;i++){
            if(!check[i]){
                check[i] = true;
                sub.add(nums[i]);

                helper(nums,ans,sub,check);
                sub.remove(sub.size() - 1);
                check[i] = false;
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> sub = new ArrayList<>();
        boolean[] check = new boolean[nums.length];
        helper(nums,ans,sub,check);
        return ans;

    }
}