class Solution {
  public int tribonacci(int n){
        if(n==0){
            return 0;
        }
        if(n==1||n==2){
            return 1;
        }
        int[] dp=new int[n+1];
        int prev2=0;
        int prev1=1;
        int curr=1;
        for(int i=3;i<=n;i++){
            int temp=prev2+prev1+curr;
            prev2=prev1;
            prev1=curr;
            curr=temp;
        }
        return curr;
    }
}