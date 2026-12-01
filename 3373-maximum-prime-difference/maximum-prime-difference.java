class Solution {
    public int maximumPrimeDifference(int[] nums) {
        int a=-1;
        int b=-1;
        int n=nums.length;
        for(int i=0;i<n;i++){
        boolean k=isprime(nums[i]);
if( k &&  a==-1){
    a=i;
    b=i;
}
else if(k )
b=i;


        }
        System.out.println(a+" "+b);
        return Math.abs(a-b);

    }
    public boolean isprime(int n) {
    if(n <= 1)
        return false;

    for(int i = 2; i * i <= n; i++) {
        if(n % i == 0)
            return false;
    }

    return true;
}
}