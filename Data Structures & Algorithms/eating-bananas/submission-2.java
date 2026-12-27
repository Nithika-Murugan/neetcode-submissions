class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int[] pilesdup = piles.clone();
        Arrays.sort(pilesdup);
        int max= pilesdup[pilesdup.length-1];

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