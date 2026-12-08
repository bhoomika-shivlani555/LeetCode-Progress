class Solution {
    public int unique(int grid[][], int dp[][],int row, int col,int n, int m)
    {
        if(row>=n || col>=m)
            return 0;
        
        if(grid[row][col]==1)
            return 0;

        if(row==n-1 && col==m-1)
        {
            return 1;
        }
        if(dp[row+1][col+1]!=-1)
            return dp[row+1][col+1];
        
        grid[row][col]=-1;
        int down=unique(grid,dp,row+1,col,n,m);
        int right=unique(grid,dp,row,col+1,n,m);
        return dp[row+1][col+1]=down+right;
    }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int n=obstacleGrid.length;
        int m=obstacleGrid[0].length;
        int dp[][]=new int[n+1][m+1];
        for(int x=0;x<=n;x++)
            Arrays.fill(dp[x],-1);
        return unique(obstacleGrid,dp,0,0,n,m);
    }
}