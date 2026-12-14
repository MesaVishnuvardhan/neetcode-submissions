class Solution {

    private boolean isSafe(List<String> board , int row , int col){
        int r = row , c = col;

        while(r >= 0 && c >= 0){
            if(board.get(r).charAt(c) == 'Q'){
                return false;
            }

            r--;
            c--;
        }

        r = row;
        c = col;

        while(r >= 0){
            if(board.get(r).charAt(c) == 'Q'){
                return false;
            }

            r--;
        }

        r = row;
        c = col;

        while(r >= 0 && c < board.get(0).length()){
            if(board.get(r).charAt(c) == 'Q'){
                return false;
            }

            r--;
            c++;
        }

        return true;
    }

    private int func(int row , List<String> board , List<List<String>> ans){
        if(row == board.size()){
            return 1;
        }

        int count = 0;

        for(int col = 0 ; col < board.get(0).length();col++){
            if(isSafe(board,row,col)){
                char [] rowArr = board.get(row).toCharArray();
                rowArr[col] = 'Q';
                board.set(row , new String(rowArr));

                count += func(row+1,board,ans);

                rowArr[col] = '.'; // backtraking
                board.set(row , new String(rowArr));
            }
        }

        return count;
    }
    public int totalNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        List<String> board = new ArrayList<>();

        for(int i = 0; i< n; i++){
            board.add(".".repeat(n));
        }

        return func(0,board,ans);

    }
}
