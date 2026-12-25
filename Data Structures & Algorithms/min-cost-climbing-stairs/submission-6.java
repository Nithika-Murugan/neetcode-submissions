class Solution {
    private int mcs(int i,int[] cost,int n,int[] dp){
        if(i>=n){
            return 0;
        }
        if(dp[i]!=-1){
            return dp[i];
        }
        return dp[i]=cost[i]+Math.min(mcs(i+1,cost,n,dp),mcs(i+2,cost,n,dp));
    }
    public int minCostClimbingStairs(int[] cost) {
        int n=cost.length;
        int[] dp=new int[n];
        Arrays.fill(dp,-1);
        return Math.min(mcs(0,cost,n,dp),(mcs(1,cost,n,dp)));    
    }
}
