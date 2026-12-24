class Solution {
    public boolean isPowerOfTwo(int n) {
        for(int i=0;i<32;i++){
            if(1<<i==n){
                return true;
            }
            if((1<<i)>n){
                return false;
            }
        }return false;
    }
}