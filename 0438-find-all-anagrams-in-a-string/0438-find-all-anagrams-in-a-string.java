class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int n1=s.length(),n2=p.length();
        List<Integer> l=new ArrayList<>();
        if(n1<n2) return l;
        int[] c1=new int [26];
        int[] c2=new int [26];
        for(int i=0;i<n2;i++){
            c1[s.charAt(i)-'a']++;
            c2[p.charAt(i)-'a']++;
        }
        //System.out.println(Arrays.toString(c1));
        //System.out.println(Arrays.toString(c2));
        if(Arrays.equals(c1,c2)) l.add(0);
        for(int i=n2;i<n1;i++){
            c1[s.charAt(i)-'a']++;
            c1[s.charAt(i-n2)-'a']--;
            if(Arrays.equals(c1,c2)) l.add(i-n2+1);
        }
        return l;
    }
}