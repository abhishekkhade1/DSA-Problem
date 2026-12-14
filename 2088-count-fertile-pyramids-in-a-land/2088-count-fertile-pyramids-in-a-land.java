
import java.util.*;

class Solution {
    public int countPyramids(int[][] grid) {

       int[][] original = new int[grid.length][];

        for (int i = 0; i < grid.length; i++) {
            original[i] = grid[i].clone();
        }

        int result = countInvertedPyramid(grid);

        // Restore original values
        for (int i = 0; i < grid.length; i++) {
            grid[i] = original[i].clone();
        }

        // Reverse row order
        Collections.reverse(Arrays.asList(grid));

        result += countInvertedPyramid(grid);

        return result;
    }

    private int countInvertedPyramid(int[][] grid) {

        int row = grid.length;
        int col = grid[0].length;

        int result = 0;

        for (int i = 1; i < row; i++) {
            for (int j = 1; j < col - 1; j++) {

                if (grid[i][j] > 0 && grid[i-1][j]  > 0 ) {

                    grid[i][j] = Math.min(grid[i-1][j],Math.min(grid[i-1][j-1], grid[i-1][j+1])) + 1;

                    result += grid[i][j] - 1; 
                }
            }
        }

        return result;
    }
}
