class Solution {
    int count(String t){
        int ct=0;
        for(char c:t.toCharArray()) if(c=='1') ct++;
        return ct;
    }
    public int numberOfBeams(String[] bank) {
        int total=0,prev=0;
        for(String i:bank){
            int cur=count(i);
            if(cur==0) continue;
            total+=(prev*cur);
            prev=cur;
        }
        return total;
        
    }
}