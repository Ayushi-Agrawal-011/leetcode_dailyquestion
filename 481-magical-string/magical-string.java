class Solution {
    public int magicalString(int n) {
        if(n<=3)
        return 1;
        String s="122";
        int si=2;
        int turn=0;
    
        while(s.length()<n){
            int ch=s.charAt(si)-'0';
            int c=0;
            while(c<ch){
                if(turn==0){
                s+="1";
                
                }
                else
                s+="2";
                c++;
            }
                 turn=1-turn;
                 si++;
        }
        int total = 0;

for(int i = 0; i < n; i++) {
    if(s.charAt(i) == '1')
        total++;
}
return total;
    }
}