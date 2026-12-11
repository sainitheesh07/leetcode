class Solution {
    int size(int num){
        int c=0;
        while(num>0){
            c++;
            num/=10;
        }
        return c;
    }
    public int totalNumbers(int[] digits) {
        int count=0;
        HashSet<Integer> hs=new HashSet<>();
        for(int i=0;i<digits.length;i++){
            int a=digits[i];
            for(int j=i+1;j<digits.length;j++){
                int b=digits[j];
                for(int k=j+1;k<digits.length;k++){
                    int c=digits[k];
                    hs.add(a*100+b*10+c);
                    hs.add(a*100+c*10+b);
                    hs.add(b*100+a*10+c);
                    hs.add(b*100+c*10+a);
                    hs.add(c*100+b*10+a);
                    hs.add(c*100+a*10+b);
                }
            }
        }
        for(Integer i:hs) System.out.print(i+" ");
        for(Integer i:hs){
            if(i%2==0 && size(i)==3) count++;
        }
        return count;
    }
}