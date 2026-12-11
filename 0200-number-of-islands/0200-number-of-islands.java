class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int  n= grid[0].length;
        int count = 0;
        boolean[][] vis = new boolean[m][n];

        for(int i = 0; i<m; i++){
            for(int j = 0 ; j<n; j++){

                if(grid[i][j] == '1' && !vis[i][j]){
                    count++;
                    dfs(i,j,vis, grid);
                }
            }
        }
        return count;


    }

    private void dfs(int i, int j, boolean[][] vis, char[][] adj){
        int m = adj.length;
        int n = adj[0].length;

          if(i < 0 || i >=m || j < 0 || j >= n|| vis[i][j] || adj[i][j]=='0'){
            return ;
        }


        vis[i][j] = true;

        // up
        dfs(i-1, j, vis, adj);

        // down
        dfs(i+1, j, vis, adj);  

        //right
        dfs(i, j-1, vis, adj);

        // left
        dfs(i, j+1, vis, adj);

      
           
    }
}