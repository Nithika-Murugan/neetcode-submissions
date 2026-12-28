class Solution {
    private boolean srch(int l, int r,int x){
        if(l>r){
            return false;
        }
        int mid=l+(r-l)/2;
        if((long)mid*mid==x){
            return true;
        }else if((long)mid*mid<x){
            return srch(mid+1,r,x);
        }else{
            return srch(l,mid-1,x);
        }
    }
    public boolean isPerfectSquare(int num) {
        return srch(0,num,num);
    }
}