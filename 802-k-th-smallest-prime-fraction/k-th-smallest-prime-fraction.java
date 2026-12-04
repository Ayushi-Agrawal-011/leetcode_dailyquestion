class Solution {
    public int[] kthSmallestPrimeFraction(int[] arr, int k) {

       PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) ->
           Long.compare((long)arr[a[1]] * arr[b[2]],
                        (long)arr[b[1]] * arr[a[2]])
       );

       for(int i = 0; i < arr.length-1; i++) {
           pq.add(new int[]{0, i, arr.length-1});
       }

       while(k-- > 1) {
           int[] rp = pq.poll();

           int i = rp[1];
           int j = rp[2];

           if(j-1 > i) {
               pq.add(new int[]{0, i, j-1});
           }
       }

       int[] rp = pq.poll();
       return new int[]{arr[rp[1]], arr[rp[2]]};
    }
}