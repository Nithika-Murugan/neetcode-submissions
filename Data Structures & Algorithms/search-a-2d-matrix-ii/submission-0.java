class Solution {
    private boolean smatrix(int i,int[][] arr, int target) {
        int m = arr.length;
        int n = arr[0].length;
        int l = 0;
        int r = n-1;
        while(l <= r) {
            int mid = l + (r-l)/2;
            int row = i;
            int col = mid;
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
    public boolean searchMatrix(int[][] matrix, int target) {
        for(int i=0;i<matrix.length;i++){
            boolean ans=smatrix(i,matrix,target);
            if (ans){
                return true;
            }
        }return false;
    }
}