class Solution {
    public int countWords(String[] words1, String[] words2) {
        HashMap<String,Integer> map=new HashMap<>();
        HashMap<String,Integer> mp=new HashMap<>();
        int c=0;
        for(String s:words1){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        for(String s:words2){
            mp.put(s,mp.getOrDefault(s,0)+1);
        }
         for(String s:words1){
            if(map.get(s)==1){
                if(mp.containsKey(s) && mp.get(s)==1)
                c++;
            }
        }
        return c;

    }
}