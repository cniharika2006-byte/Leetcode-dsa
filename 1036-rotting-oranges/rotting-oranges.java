class Solution {
    public int orangesRotting(int[][] grid) {
        int m= grid.length;
        int n = grid[0].length;
        Queue<int []> queue= new ArrayDeque();
        for(int row =0; row<m; row++){
            for(int col =0; col<n; col++){
                if (grid[row][col]==2) queue.offer(new int[]{row, col});
            }
        }
        int [] dr={-1,0,1,0};
        int [] dc={0, 1,0,-1};
        int count =0;
        while(! queue.isEmpty()){
            int levelsize= queue.size();
            for(int i=0; i<levelsize; i++){
                int [] front= queue.poll();
                int row = front[0];
                int col = front[1];
                for(int k =0; k<=3; k++){
                    int nrow = row+dr[k];
                    int ncol = col+dc[k];
                    if(nrow<0 || ncol<0 || nrow>=m || ncol>=n || grid[nrow][ncol]!=1) continue;
                    queue.offer(new int []{nrow, ncol});
                    grid[nrow][ncol]=2;
                }
            }
            if (!queue.isEmpty()) count++;

        }
        for(int row =0; row<m; row++){
            for(int col =0; col<n; col++){
                if (grid[row][col]==1) return -1;
            }
        }
        return count;
        
        
    }
}