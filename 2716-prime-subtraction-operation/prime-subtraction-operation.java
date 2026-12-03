class Solution {
    public boolean primeSubOperation(int[] nums) {
        return fn(nums,nums.length-2);
    }
    public boolean fn(int[]nums,int i){
        if(i<0)
        return true;
   if (nums[i] < nums[i + 1]) {
            return fn(nums, i - 1);
        }

        int prime = mini(nums[i] - nums[i + 1] + 1, nums[i]);

        if (prime == -1)
            return false;

        nums[i] -= prime;

        return fn(nums, i - 1);
            
        
    }
  public int mini(int start, int end) {
        for (int p = start; p < end; p++) {
            if (isPrime(p))
                return p;
        }
        return -1;
    }
public boolean isPrime(int n) {
        if (n < 2) return false;

        for (int j = 2; j * j <= n; j++) {
            if (n % j == 0)
                return false;
        }
        return true;
    }
}
