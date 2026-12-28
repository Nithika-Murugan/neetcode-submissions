class Solution {
    public int mySqrt(int x) {
        return srch(0,x,x);
    }
    private int srch(int l, int r,int x){
        if(l>r){
            return r;
        }
        int mid=l+(r-l)/2;
        if((long)mid*mid==x){
            return mid;
        }else if((long)mid*mid<x){
            return srch(mid+1,r,x);
        }else{
            return srch(l,mid-1,x);
        }
    }
}