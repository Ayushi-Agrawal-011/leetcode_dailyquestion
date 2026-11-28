class Solution {
    public boolean canBeIncreasing(int[] nums) {
        int c=0;
        for(int i=1;i<nums.length;i++){
            if(nums[i]<=nums[i-1]){
                c++;
                if (i > 1 && nums[i] <= nums[i-2] &&
                    i < nums.length-1 && nums[i+1] <= nums[i-1])
                    return false;
            }
            if(c>1)
            return false;
        }
        return c<=1;
    }
}