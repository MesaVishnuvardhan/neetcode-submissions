class Solution {

    private boolean isPalindrome(String s , int start , int end){
        while(start <= end){
            if(s.charAt(start++) != s.charAt(end--)){
                return false;
            }
        }

        return true;
    }

    private void func(int ind , List<String> path , String s , List<List<String>> ans){
        if(ind == s.length()){
            ans.add(new ArrayList<>(path));
            return;
        }

        for(int i = ind ; i <s.length();i++){
            if(isPalindrome(s,ind,i)){
                path.add(s.substring(ind , i+1));


                func(i+1 , path , s , ans);

                path.remove(path.size()-1);
            }
        }
    }
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        List<String> path = new ArrayList<>();

        func(0 , path , s , ans);

        return ans;

    }
}
