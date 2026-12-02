class Solution {
    public int sumOfPrimesInRange(int no) {
        int a=no;
        int b=reverse(no);
        int left=Math.min(a,b);
        int right=Math.max(a,b);
          int[] ans = new int[right + 1];
int n=right+1;
Arrays.fill(ans, 1);

ans[0] = 0;
ans[1] = 0;

for (int i = 2; i * i <= right; i++) {
    if (ans[i] == 1) {
        for (int j = i * i; j <= right; j += i) {
            ans[j] = 0;
        }
    }
}
int sum=0;
for(int i=left;i<=right;i++){
    if(ans[i]==1)
    sum+=i;
}
return sum;
    }
    public int reverse(int n) {
    int rev = 0;

    while (n > 0) {
        int digit = n % 10;
        rev = rev * 10 + digit;
        n /= 10;
    }

    return rev;
}
}