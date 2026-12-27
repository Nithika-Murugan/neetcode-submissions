class Solution {
    public boolean searchMatrix(int[][] arr, int target) {
        int m = arr.length;
        int n = arr[0].length;

        int l = 0;
        int r = m*n-1;

        while(l <= r) {
            int mid = l + (r-l)/2;

            int row = mid/n;
            int col = mid%n;

            if(arr[row][col] == target) {
                return true;
            }
            else if(arr[row][col] > target) {
                r = mid-1;
            }
            else {
                l = mid+1;
            }
        }

        return false;
    }
}