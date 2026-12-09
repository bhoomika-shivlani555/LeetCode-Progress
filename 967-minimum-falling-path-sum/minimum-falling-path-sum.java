//memoisation+recursion will give tle ….so use tabulation 
class Solution {
    public int pathsum(int matrix[][],int dp[][], int row, int col,int n, int m)
    {
        if(col>=m || col<0)
            return Integer.MAX_VALUE;
        if(row==n-1)
            return dp[row+1][col+1]=matrix[row][col];
        
        if(dp[row+1][col+1]!=-1)
            return dp[row+1][col+1];

        int left=0,right=0,down=0;
        left=pathsum(matrix,dp,row+1,col-1,n,m);
        right=pathsum(matrix,dp,row+1,col+1,n,m);
        down=pathsum(matrix,dp,row+1,col,n,m);

        return dp[row+1][col+1]=Math.min(Math.min(left,right),down)  +  matrix[row][col];
    }

    public int minFallingPathSum(int[][] matrix) {
        int n=matrix.length,m=matrix[0].length;
        int dp[][]=new int[n+1][m+1];
        // for(int x=0;x<=n;x++)
        //     Arrays.fill(dp[x],-1);

        // int ans=Integer.MAX_VALUE;
        // for(int col=0; col<m; col++)
        //     ans = Math.min(ans,pathsum(matrix,dp,0,col,n,m));
        // return ans;

        for(int x=1;x<=m;x++)
        {
            dp[0][x]=0;
            dp[1][x]=matrix[0][x-1];
        }
        
        dp[0][0]=0;
        for(int x=0;x<=n;x++)
            dp[x][0]=Integer.MAX_VALUE;
        for(int x=2;x<=n;x++)
        {
            for(int y=1;y<=m;y++)
            {
                int left=Integer.MAX_VALUE,right=0,down=0;
                if(y<m)
                    left=dp[x-1][y+1];
                right=dp[x-1][y];
                down=dp[x-1][y-1];
                dp[x][y]=Math.min(Math.min(left,right),down)+ matrix[x-1][y-1];
            }
        }

        int ans=Integer.MAX_VALUE;
        for(int x=1;x<=m;x++)
            ans=Math.min(ans,dp[n][x]);
        return ans;
    }
}