
import java.util.*;

class Solution {
    public int countPyramids(int[][] grid) {

        int[][] copy = new int[grid.length][];

        for (int i = 0; i < grid.length; i++) {
            copy[i] = grid[i].clone();
        }

        int result = countInvertedPyramid(copy);

        Collections.reverse(Arrays.asList(copy));

        result += countInvertedPyramid(copy);

        return result;
    }

    private int countInvertedPyramid(int[][] grid) {

        int row = grid.length;
        int col = grid[0].length;

        int[][] dp = new int[row][col];
        int result = 0;

        for (int i = 0; i < row; i++) {
            dp[i] = grid[i].clone();
        }

        for (int i = 1; i < row; i++) {
            for (int j = 1; j < col - 1; j++) {

                if (grid[i][j] == 1) {

                    dp[i][j] = 1 + Math.min(
                        dp[i-1][j],
                        Math.min(dp[i-1][j-1], dp[i-1][j+1])
                    );

                    result += dp[i][j] - 1;
                }
            }
        }

        return result;
    }
}
