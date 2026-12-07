class Solution {

    private void func(int ind , List<Integer> current , List<List<Integer>> ans , int [] nums){
        if(ind == nums.length){
            ans.add(new ArrayList<>(current));
            return;
        }

        current.add(nums[ind]);

        func(ind+1 , current , ans , nums);

        current.remove(current.size()-1);

        for(int i = ind ; i < nums.length;i++){
            if(nums[ind] != nums[i]){
                func(i , current , ans , nums);
                return;
            }
        }

        func(nums.length, current , ans , nums);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        Arrays.sort(nums);
        func(0,current , ans , nums);
        return ans;
    }
}
