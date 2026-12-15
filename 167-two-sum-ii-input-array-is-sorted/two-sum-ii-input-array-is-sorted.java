class Solution {
    public int[] twoSum(int[] nums, int target) {
      int[]ans=new int[2];
      HashSet<Integer> ll=new HashSet<>();
      for(int x:nums){
        ll.add(x);
      }
      for(int i=0;i<nums.length;i++){
        int x=nums[i];
        int y=target-nums[i];
        if(ll.contains(y)){
            ans[0]=i+1;
            int ei=i+1;
            while(ei<nums.length){
                if(nums[ei]==y)
                break;
                ei++;
            }
            ei++;
            ans[1]=ei;
break;
        }
      }
      return ans;
    }
}