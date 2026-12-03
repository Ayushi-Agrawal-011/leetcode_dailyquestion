class Solution {
    public List<Integer> maxPrimes(int n, int s) {
        List<Integer> ans=new ArrayList<>();
          boolean[] prime = new boolean[n + 1];

    Arrays.fill(prime, true);

    prime[0] = false;
    prime[1] = false;

    for (int i = 2; i * i <= n; i++) {
        if (prime[i]) {
            for (int j = i * i; j <= n; j += i) {
                prime[j] = false;
            }
        }
    }

    fn(n,s,0,ans,prime,2);
    return ans;
    }
    public void fn(int n,int s,int curr,List<Integer> ans,boolean[]prime,int i){
        if(curr>s || i>n)
        return;
       if(!prime[i])
       fn(n,s,curr,ans,prime,i+1);
       else{
       int t=curr+i;
       if(t<=s){
        ans.add(i);
        fn(n,s,curr+i,ans,prime,i+1);
       // ans.remove(ans.size()-1);
       }
       }

    }
}