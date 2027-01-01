class Solution {
    public int minOperationsMaxProfit(int[] arr, int boardcost, int run) {
        int board=0;
        int wait=0;
        int j=1;
        int i=0;
        int ans=0;
        int k=-1;
        int sum=Arrays.stream(arr).sum();
        while(sum!=0 ||wait!=0){
            int customer=wait;
            wait=0;
if(i<arr.length){
customer+=arr[i];
sum-=arr[i];
}
            if(customer<=4){
                board+=customer;
            }
            else{
                board+=4;
                wait+=(customer-4);
            }
     int   p=board*boardcost-j*run;
    if(ans<p){
        ans=p;
      k=j;
    }
j++;
i++;


        }
        if(k==-1)
      return -1;
      return k;
    }
}