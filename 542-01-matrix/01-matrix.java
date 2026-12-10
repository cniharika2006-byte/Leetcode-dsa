class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int [][] ans = new int[m][n];
        Queue< int[]> queue = new ArrayDeque<>();
        for(int row =0; row<m; row++){
            for(int col =0; col<n; col++){
                if (mat[row][col]==0) queue.offer(new int[]{row, col, 0});
                else ans[row][col]= Integer.MAX_VALUE;
            }
        }
        int [] dr={-1, 0, 1, 0};
        int [] dc={0, 1, 0, -1};
        while(! queue.isEmpty()){
            int [] front = queue.poll();
            int row =front[0];
            int col = front[1];
            int currdist= front[2];
            for(int k =0; k<=3; k++){
                int nrow= row+dr[k];
                int ncol = col+dc[k];
                if(nrow<0 || ncol<0 || nrow>=m || ncol>=n || ans[nrow][ncol]<=currdist+1) continue;
                queue.offer(new int[]{nrow, ncol, currdist+1});
                ans[nrow][ncol]= currdist+1;
            }

        }
        return ans ;


        
    }
}