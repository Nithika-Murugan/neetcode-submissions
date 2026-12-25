class Solution {
    void print(List<Integer> lt,int i,int[] nums,int n,List<List<Integer>> ans){
        if(i==n){
            ans.add(new ArrayList<>(lt));
            return;
        }
        lt.add(nums[i]);
        print(lt,i+1,nums,n,ans);
        lt.remove(lt.size()-1);
        print(lt,i+1,nums,n,ans);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList();
        List<Integer> lt=new ArrayList();
        print(lt,0,nums,nums.length,ans);
        return ans;
    }
}
