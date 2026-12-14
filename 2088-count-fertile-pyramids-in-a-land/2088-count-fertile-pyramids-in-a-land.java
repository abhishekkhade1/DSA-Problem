class Solution {
    public int countPyramids(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;
        int count = 0;

        // normal pyramids
        for (int i = m - 2; i >= 0; i--) {
            for (int j = 1; j < n - 1; j++) {
                if (grid[i][j] > 0) {
                    int min = Math.min(grid[i + 1][j],
                              Math.min(grid[i + 1][j - 1], grid[i + 1][j + 1]));
                    grid[i][j] = min + 1;
                    count += min;
                }
            }
        }

        //inverse pyramids 
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) continue;

                int min = 0;
                if (i > 0 && j > 0 && j < n - 1) {
                    min = Math.min(grid[i - 1][j],
                          Math.min(grid[i - 1][j - 1], grid[i - 1][j + 1]));
                }
                grid[i][j] = min + 1; 
                count += min;
            }
        }

        return count;
    }
}
