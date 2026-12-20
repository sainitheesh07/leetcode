class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        HashMap<Character,Integer> hp=new HashMap<>();
        HashMap<Character,Integer> h1=new HashMap<>();
        for(int i=0;i<chars.length();i++) hp.put(chars.charAt(i),limits[i]);
        for(char c:word.toCharArray()) h1.put(c,h1.getOrDefault(c,0)+1);
        int count=0;
        for(char c:hp.keySet()){
            count+=Math.min(hp.getOrDefault(c,0),h1.getOrDefault(c,0));
        }
        return count;
    }
}