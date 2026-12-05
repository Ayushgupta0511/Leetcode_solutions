class Solution {
    public List<List<String>> solveNQueens(int n) {
        int col = 0;
        char[][] arr = new char[n][n];
        List<List<String>> parent = new ArrayList<>();
        for(int i =0;i<n;i++){
            for(int j=0;j<n;j++){
                arr[i][j] ='.';
            }
        }
        solve(col,n,arr,parent);
        return parent;
    }
    void solve(int col, int n,char[][] arr,List<List<String>> parent){
        if(col == n){
            
            List<String> list = new ArrayList<>();
            for(int i =0;i<arr[0].length;i++){
                String s = "";
                s = new String(arr[i]);
                list.add(s);
            }
            parent.add(new ArrayList<>(list));
            return;
        }
        for(int row = 0; row < n; row++){
            if(fill(col,n,arr,row)){
                arr[row][col] = 'Q';
                solve(col+1,n,arr,parent);
                arr[row][col] = '.';
            }
        }
    }
    boolean fill(int col, int n, char[][] arr , int row){
        int drow = row;
        int dcol = col;
        while(row >= 0 && col >= 0){
            if(arr[row][col] == 'Q'){
                return false;
            }
            row--;
            col--;
        }
        row = drow;
        col = dcol;
        while(col >= 0){
            if(arr[row][col] == 'Q'){
                return false;
            }
            col--;
        }
        row = drow;
        col = dcol;
        while(row < n && col >= 0){
            if(arr[row][col] == 'Q'){
                return false;
            }
            row++;
            col--;
        }
        return true;
    }
}