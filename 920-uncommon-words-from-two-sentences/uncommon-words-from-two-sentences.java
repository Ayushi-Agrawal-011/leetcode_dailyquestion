class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        String[]words1=s1.split("\\s+");
        String[]words2=s2.split("\\s+");
           HashMap<String,Integer> map=new HashMap<>();
        HashMap<String,Integer> mp=new HashMap<>();
        List<String> ll= new ArrayList<>();

        int c=0;
        for(String s:words1){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        for(String s:words2){
            mp.put(s,mp.getOrDefault(s,0)+1);
        }
         for(String s:words1){
           if(map.get(s)==1 &&!mp.containsKey(s))
           ll.add(s);
        }
          for(String s:words2){
           if(mp.get(s)==1 && !map.containsKey(s))
           ll.add(s);
        }
        String[]ans=new String[ll.size()];
        int i=0;
        for(String s:ll){
            ans[i]=s;
            i++;
        }
        return ans;
    }
}