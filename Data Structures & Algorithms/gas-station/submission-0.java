class Solution {
    public int canCompleteCircuit(int[] nums, int[] cost) {
        int gas = 0;
        int total = 0;
        int start = 0;

        int n = nums.length;

        for (int i = 0; i < n; i++) {

            gas += nums[i] - cost[i];
            total += nums[i] - cost[i];

            if (gas < 0) {
                start = i + 1;
                gas = 0;
            }
        }

        if (total < 0) {
            return -1;
        }

        return start;
    }
}