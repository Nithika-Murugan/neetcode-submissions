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
    public boolean judgeSquareSum(int c) {
        int limit = (int) Math.floor(Math.sqrt(c));
        for(int a=0;a<=limit;a++){
            int target=c-(a*a);
            boolean ans=srch(a,limit,target);
            if(ans){
                return true;
            }
        }
        return false;
    }
}
