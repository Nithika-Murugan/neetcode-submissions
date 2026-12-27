class Solution {
    public boolean searchMatrix(int[][] arr, int target) {
        for(int i=0;i<arr.length*arr[0].length;i++){
            if(arr[i/arr[0].length][i%arr[0].length] == target){
                return true;
            }
        }
        return false;
    }
}
