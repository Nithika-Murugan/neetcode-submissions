class Solution {
    private boolean sub(int i,int[] nums,int rem,Boolean[][] dp){
        if(rem==0){
            return true;
        }
        if(i==nums.length||rem<0){
            return false;
        }
        if(dp[i][rem]!=null){
            return dp[i][rem];
        }
        boolean take=sub(i+1,nums,rem-nums[i],dp);
        boolean skip=sub(i+1,nums,rem,dp);
        return dp[i][rem]=take||skip;
    }
    public boolean canPartition(int[] nums) {
        int n=nums.length;
        int total=0;
        for(int i=0;i<n;i++){
            total+=nums[i];
        }
        Boolean[][] dp=new Boolean[n][total/2 +1];
        if(total%2!=0){
                return false;
            }
        return sub(0,nums,total/2,dp);
    }
}
