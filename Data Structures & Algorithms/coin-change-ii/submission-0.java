static final int INF = 100000000;
class Solution {
    private int sub(int i,int[] nums,int rem,Integer[][] dp){
        if(rem==0){
            return 1;
        }
        if(i==nums.length||rem<0){
            return 0;
        }
        if(dp[i][rem]!=null){
            return dp[i][rem];
        }
        int take=0;
        if(nums[i] <= rem) {
            take =sub(i, nums, rem-nums[i], dp);
        }
        int skip=sub(i+1,nums,rem,dp);
        return dp[i][rem]=take+skip;
    }
    public int change(int amount,int[] nums) {
        int n=nums.length;
        Integer[][] dp=new Integer[n][amount+1];
        int ans = sub(0, nums, amount, dp);
        return ans;
    }
}