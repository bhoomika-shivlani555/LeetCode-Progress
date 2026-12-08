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
        // for(int x=0;x<=n;x++)
        //     Arrays.fill(dp[x],-1);
        // return unique(obstacleGrid,dp,0,0,n,m);

        if(obstacleGrid[n-1][m-1]==1)
            return 0;
        for(int x=0;x<=n;x++)
            dp[x][m]=0;
        Arrays.fill(dp[n],0);
        dp[n-1][m-1]=1;

        for(int x=n-1;x>=0;x--)
        {
            for(int y=m-1;y>=0;y--)
            {
                if(obstacleGrid[x][y]==1)
                    dp[x][y]=0;
                else if(x==n-1 && y==m-1)
                    continue;
                else
                    dp[x][y]=dp[x+1][y]+dp[x][y+1];
            }
        }
        return dp[0][0];
    }
}