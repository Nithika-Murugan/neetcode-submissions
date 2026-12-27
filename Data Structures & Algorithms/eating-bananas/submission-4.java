class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max=Integer.MIN_VALUE;
        for(int pile:piles){
            max=Math.max(max,pile);
        }
        int l=1;
        int r=max;
        int res=r;
        while(l<=r){
            int k=l+(r-l)/2;
            int totalhours=0;
            for(int i=0;i<piles.length;i++){
                totalhours+=Math.ceil((double)piles[i] /k);
            }
            if(totalhours<=h){
                res=k;
                r=k-1;
            }
            else{
                l=k+1;
            }
        }
        return res;
    }
}