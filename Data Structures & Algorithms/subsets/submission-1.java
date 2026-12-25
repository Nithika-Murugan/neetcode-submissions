class Solution {
    void print(List<Integer> lt,int i,int[] nums,List<List<Integer>> ans){
        if(i==nums.length){
            ans.add(new ArrayList<>(lt));
            return;
        }
        lt.add(nums[i]);
        print(lt,i+1,nums,ans);
        lt.remove(lt.size()-1);
        print(lt,i+1,nums,ans);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList();
        List<Integer> lt=new ArrayList();
        print(lt,0,nums,ans);
        return ans;
    }
}
