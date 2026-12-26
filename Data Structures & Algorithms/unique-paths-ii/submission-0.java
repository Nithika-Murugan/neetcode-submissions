class Solution {
    public int uniquePathsWithObstacles(int[][] og) {
        int m=og.length;
        int n=og[0].length;
        int[] prev=new int[n];
        for(int i=0;i<m;i++){
            int[] curr=new int[n];
            for(int j=0;j<n;j++){
                if(og[i][j]==1){
                    curr[j]=0;
                }
                else if(i==0&&j==0){
                    curr[j]=1;
                }
                else{
                    int up=(i>0)?prev[j]:0;
                    int left=(j>0)?curr[j-1]:0;
                    curr[j]=up+left;
                }
            }
            prev=curr;
        }
        return prev[n-1];
    }
}