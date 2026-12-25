class Solution {
    private int b(int i,int[] nums,int[] dp){
        if(i>nums.length-1){
           return 0;
        }
        if(dp[i]!=-1){
            return dp[i];
        }
        int canRob=nums[i]+b(i+2,nums,dp);
        int cannotRob=b(i+1,nums,dp);
        return dp[i]=Math.max(canRob,cannotRob);
    }
    public int rob(int[] nums) {
        int[] dp=new int[nums.length];
        Arrays.fill(dp,-1);
        return b(0,nums,dp);
    }
}
