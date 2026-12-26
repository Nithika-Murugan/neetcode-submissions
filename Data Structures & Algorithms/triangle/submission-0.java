class Solution {
    private int mps(int i,int j,int m,int n,List<List<Integer>> grid,int[][] dp){
        if(i==m){
            return 0;
        }
        if(i==m-1){
            return grid.get(i).get(j);
        }
        if(dp[i][j]!=-100000){
            return dp[i][j];
        }
        int down=mps(i+1,j,m,n,grid,dp);
        int right=mps(i+1,j+1,m,n,grid,dp);
        return dp[i][j]=grid.get(i).get(j)+Math.min(down,right);
    }

    public int minimumTotal(List<List<Integer>> triangle) {
        int m=triangle.size();
        int n=triangle.get(0).size();
        int[][] dp=new int[m][m];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i],-100000);
        }
        return mps(0,0,m,n,triangle,dp);
    }
}