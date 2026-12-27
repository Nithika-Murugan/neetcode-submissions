class Solution {
    int fun(int i, int[] nums, int n,int[] dp) {
        if (i > n) {
            return 0;
        }
        if(dp[i]!=-1){
            return dp[i];
        }
        int rob = nums[i] + fun(i + 2, nums, n,dp);
        int skip = fun(i + 1, nums, n,dp);
        return dp[i]=Math.max(rob, skip);
    }
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];
        int[] dp1=new int[n];
        int[] dp2=new int[n];
        Arrays.fill(dp1,-1);
        Arrays.fill(dp2,-1);
        int ans1 = fun(0, nums, n - 2,dp1);
        int ans2 = fun(1, nums, n - 1,dp2);
        return Math.max(ans1, ans2);
    }
}