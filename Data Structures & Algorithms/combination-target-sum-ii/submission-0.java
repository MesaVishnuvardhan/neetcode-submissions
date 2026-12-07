class Solution {

    private void func(int ind , int sum , List<Integer> current , List<List<Integer>> ans , int [] candidates){
        if(sum == 0 ){
            ans.add(new ArrayList<>(current));
            return;
        }

        if(sum < 0 || ind == candidates.length){
            return;
        }

        current.add(candidates[ind]);

        func(ind+1 , sum-candidates[ind] , current , ans , candidates);

        current.remove(current.size()-1);

        for(int i = ind ; i< candidates.length;i++){
            if(candidates[ind] != candidates[i]){
                func(i , sum , current , ans , candidates);
                return;
            }
        }

        func(candidates.length , sum , current , ans , candidates);
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        Arrays.sort(candidates);

        func(0,target,current,ans,candidates);

        return ans;
    }
}
