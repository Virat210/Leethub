
class Solution {
    public int maximalSquare(char[][] matrix) {

        int rows = matrix.length;
        int cols = matrix[0].length;

        int[][] dp = new int[rows][cols];

        for(int i = 0; i < rows; i++) {
            Arrays.fill(dp[i], -1);
        }

        int maxSide = 0;

        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                int side = solve(i, j, matrix, dp);
                maxSide = Math.max(maxSide, side);
            }
        }

        return maxSide * maxSide;
    }

    public int solve(int i, int j, char[][] matrix, int[][] dp) {

        int rows = matrix.length;
        int cols = matrix[0].length;

        if(i >= rows || j >= cols) {
            return 0;
        }

        if(matrix[i][j] == '0') {
            return dp[i][j] = 0;
        }

        if(dp[i][j] != -1) {
            return dp[i][j];
        }

        int right = solve(i, j+1, matrix, dp);
        int down = solve(i+1, j, matrix, dp);
        int diagonal = solve(i+1, j+1, matrix, dp);

        return dp[i][j] = 1 + Math.min(
            Math.min(right, down), diagonal
        );
    }
}
