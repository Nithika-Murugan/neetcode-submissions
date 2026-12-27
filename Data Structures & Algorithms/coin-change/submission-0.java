class Solution {
    private int sub(int i,int[] nums,int rem,Integer[][] dp){
        if(rem==0){
            return 0;
        }
        if(i==nums.length||rem<0){
            return Integer.MAX_VALUE;
        }
        if(dp[i][rem]!=null){
            return dp[i][rem];
        }
        int take=Integer.MAX_VALUE;
        if(nums[i] <= rem) {
            int temp = sub(i, nums, rem-nums[i], dp);
            if(temp != Integer.MAX_VALUE) {
                take = 1 + temp;
            }
        }
        int skip=sub(i+1,nums,rem,dp);
        return dp[i][rem]=Math.min(take,skip);
    }
    public int coinChange(int[] nums,int amount) {
        int n=nums.length;
        Integer[][] dp=new Integer[n][amount+1];
        int ans = sub(0, nums, amount, dp);
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}