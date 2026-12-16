class Solution {
    public int minimumOperations(int[] nums, int start, int target) {
        int ans=Integer.MAX_VALUE;
        Queue<Pair> q=new LinkedList<>();
            boolean[] visited = new boolean[1001];
q.add(new Pair(start,0));
    if(start >= 0 && start <= 1000)
            visited[start] = true;
while(!q.isEmpty()){
    Pair rp=q.poll();

    if(rp.currx==target){
   return rp.count;
    }
     if(rp.currx < 0 || rp.currx > 1000)
                continue;
    int c=rp.count;
    int currx=rp.currx;
    for(int i=0;i<nums.length;i++){
        int a=currx+nums[i];
        int b=currx-nums[i];
        int d=currx^nums[i];
         if(a == target || b == target || d == target)
                    return c + 1;
                     if(a >= 0 && a <= 1000 && !visited[a]) {
                    visited[a] = true;
                    q.add(new Pair(a, c + 1));
                }

                if(b >= 0 && b <= 1000 && !visited[b]) {
                    visited[b] = true;
                    q.add(new Pair(b, c + 1));
                }

                if(d >= 0 && d <= 1000 && !visited[d]) {
                    visited[d] = true;
                    q.add(new Pair(d, c + 1));
                }
    }
}
return -1;
    }
    class Pair{
        int currx;
        int count;
     
        public Pair(int currx,int count){
            this.currx=currx;

            this.count=count;
         
        }
    }
}