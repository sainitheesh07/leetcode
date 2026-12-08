class Solution {
    public int countKeyChanges(String s) {
        s=s.toLowerCase();
        int count=0;
        for(int i=0;i<s.length()-1;i++){
            char c=s.charAt(i);
            char ch=s.charAt(i+1);
            if(ch!=c) count++;
        }
        return count;
    }
}