class Solution {
    public String getHint(String secret, String guess) {
        int c=0,d=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<secret.length();i++){
            if(secret.charAt(i)==guess.charAt(i)){
                c++;
            }
            else{
map.put((int)(secret.charAt(i)),map.getOrDefault((int)(secret.charAt(i)),0)+1);
mp.put((int)(guess.charAt(i)),mp.getOrDefault((int)(guess.charAt(i)),0)+1);
            }
        }
        for(int k:map.keySet()){
            if(mp.containsKey(k)){
                d+=Math.min(map.get(k),mp.get(k));
            }
        }
        return c+"A"+d+"B";
    }
}