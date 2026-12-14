class Solution {

    private void func( int last , int n, List<Integer> current , List<List<Integer>> ans , int k ){
        if(current.size() == k){
            ans.add(new ArrayList<>(current));
            return;
        }

        if(current.size() > k){
            return;
        }

        for(int i = last ; i <= n; i++){
                current.add(i);

                func(i+1, n ,  current , ans , k);

                current.remove(current.size()-1);
            }
    }
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();


        func(1 , n , current , ans , k);

        return ans;
    }
}