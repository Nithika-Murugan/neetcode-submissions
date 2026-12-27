static final int INF = 100000000;
class Solution {
    private int sub(int i,int[] nums,int rem,Integer[][] dp){
        if(rem==0){
            return 0;
        }
        if(i==nums.length||rem<0){
            return INF;
        }
        if(dp[i][rem]!=null){
            return dp[i][rem];
        }
        int take=INF;
        if(nums[i] <= rem) {
            take =1+ sub(i, nums, rem-nums[i], dp);
        }
        int skip=sub(i+1,nums,rem,dp);
        return dp[i][rem]=Math.min(take,skip);
    }
    public int coinChange(int[] nums,int amount) {
        int n=nums.length;
        Integer[][] dp=new Integer[n][amount+1];
        int ans = sub(0, nums, amount, dp);
        return ans >= INF ? -1 : ans;
    }
}