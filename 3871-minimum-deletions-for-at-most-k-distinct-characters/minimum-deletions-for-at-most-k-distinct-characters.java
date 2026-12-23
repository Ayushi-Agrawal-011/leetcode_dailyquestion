class Solution {
    public int minDeletion(String s, int k) {
       Map<Character,Integer> map = new HashMap<>();

for(char ch : s.toCharArray()){
    map.put(ch, map.getOrDefault(ch, 0) + 1);
}

map = map.entrySet().stream()
    .sorted((a, b) -> a.getValue() - b.getValue())
    .collect(Collectors.toMap(
        Map.Entry::getKey,
        Map.Entry::getValue,
        (a, b) -> a,
        LinkedHashMap::new
    ));
        if(map.size()<=k)
        return 0;
        int d=map.size()-k;
        int ans=0;
        int c=0;
        for(Character kl:map.keySet()){
            if(c==d)
            return ans;

            int f=map.get(kl);
           ans+=f;
           c++;
        }
        return 0;




    }
}