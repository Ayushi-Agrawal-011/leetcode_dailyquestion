class Solution {
    public long countSubarrays(int[] nums, int k) {
        TreeMap<Integer,Integer>map=new TreeMap<>();
        int maxi=Arrays.stream(nums).max().getAsInt(); 
        int ei=0,si=0;
       long ans=0;
        while(ei<nums.length){
            map.put(nums[ei],map.getOrDefault(nums[ei],0)+1);
           while(map.getOrDefault(maxi,0)>=k){
                ans+=(nums.length-ei);
                map.put(nums[si],map.get(nums[si])-1);

                if(map.get(nums[si])==0)
                    map.remove(nums[si]);

                si++;
            }
            ei++;
        }
        return ans;
    }
}