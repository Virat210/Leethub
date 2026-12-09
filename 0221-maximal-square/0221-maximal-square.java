class Solution {
    public int maximalSquare(char[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;

        int dp[][] = new int[n][m];

        for(int i = 0; i < n; i++){
            Arrays.fill(dp[i], -1);
        }

        int side = 0;

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                side = Math.max(side, recall(matrix, i, j, dp));
            }
        }

        return side * side;
    }

    public int recall(char matrix[][], int i, int j, int dp[][]){

        if(i >= matrix.length || j >= matrix[0].length){
            return 0;
        }

        if(matrix[i][j] == '0'){
            return 0;
        }

        if(dp[i][j] != -1){
            return dp[i][j];
        }

        int right = recall(matrix, i, j+1, dp);
        int down = recall(matrix, i+1, j, dp);
        int diagonal = recall(matrix, i+1, j+1, dp);

        dp[i][j] = 1 + Math.min(right, Math.min(down, diagonal));

        return dp[i][j];
    }
}