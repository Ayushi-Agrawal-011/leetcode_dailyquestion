class Solution {
    public long[] getDistances(int[] arr) {
        long[] ans=new long[arr.length];
        HashMap<Integer,List<Integer>> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(!map.containsKey(arr[i]))
            map.put(arr[i],new ArrayList<>());
            map.get(arr[i]).add(i);
        }
         for(List<Integer> list:map.values()){
            long total=0;
            for(int x:list){
                total+=x;
            }
            long prefix=0;
            for(int j=0;j<list.size();j++){
                int x=list.get(j);
                long left=(long)x*j-prefix;
                prefix+=x;
                long right=total-prefix-(long)x*(list.size()-j-1);
                ans[x]=left+right;
            }
         }
         return ans;}
}
