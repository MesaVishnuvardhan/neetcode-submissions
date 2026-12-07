class Solution {

    private void func(int ind , int sum , List<Integer> current , List<List<Integer>> ans , int [] nums){
        if(sum == 0){
            ans.add(new ArrayList<>(current));
            return;
        }

        if(sum < 0 || ind == nums.length){
            return ;
        }

        current.add(nums[ind]);

        func(ind , sum-nums[ind] , current , ans , nums);

        current.remove(current.size()-1);

        func(ind+1 , sum,current,ans,nums);
    } 
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        func(0,target,current,ans,nums);

        return ans;
    }
}
