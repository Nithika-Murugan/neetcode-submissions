class Solution {
    private int fibb(int n,int[] dp){
        if(n==1||n==2){
            return n;
        }
        if(dp[n]!=0){
            return dp[n];
        }
        return dp[n]=fibb(n-1,dp)+fibb(n-2,dp);
    }
    public int climbStairs(int n) {
        int[] dp=new int[n+1];
        return fibb(n,dp);
    }
}
