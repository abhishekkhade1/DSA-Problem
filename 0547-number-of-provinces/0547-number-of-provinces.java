class Solution {
    public int findCircleNum(int[][] isConnected) {
        boolean[] vis = new boolean[isConnected.length];
        int count = 0;

        for(int i = 0; i<isConnected.length; i++){
            if(!vis[i]){
                count++;
                dfs(i, isConnected, vis);
            }
        }
        return count;
    }

    private void dfs(int i, int[][] adj, boolean[] vis){

        vis[i] = true;

        for(int j = 0; j<adj.length;j++){

            if(adj[i][j] == 1 && !vis[j]){
                dfs(j,adj, vis);
            }
        }
    }
}