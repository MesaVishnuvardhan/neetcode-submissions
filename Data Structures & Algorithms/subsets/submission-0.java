class Solution {

    private void func(int ind , List<Integer> current , List<List<Integer>> ans , int [] nums){
        if(ind == nums.length){
            ans.add(new ArrayList<>(current));
            return;
        }

        func(ind+1 , current , ans , nums);

        current.add(nums[ind]);

        func(ind+1 , current , ans , nums);

        current.remove(current.size()-1);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        func(0,current , ans , nums);

        return ans;
    }
}
