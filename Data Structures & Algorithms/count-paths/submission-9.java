public class Solution {
    private int up(int[][] dp,int i,int j,int m, int n){
        if (i >= m || j >= n) {
            return 0;
        }
        if (i == m-1 && j == n-1) {
            return 1;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int down=up(dp,i+1,j,m,n);
        int right=up(dp,i,j+1,m,n);
        return dp[i][j]=down+right;
    }
    public int uniquePaths(int m, int n) {
        int[][] dp=new int[m][n];
        for(int i=0;i<dp.length;i++){
            Arrays.fill(dp[i],-1);
        }
        return up(dp,0,0,m,n);
    }
}
