class Solution {
    int size(int num){
        int c=0;
        while(num>0){
            c++;
            num/=10;
        }
        return c;
    }
    public int[] findEvenNumbers(int[] digits) {
        HashSet<Integer> hs=new HashSet<>();
        for(int i=0;i<digits.length;i++){
            for(int j=i+1;j<digits.length;j++){
                for(int k=j+1;k<digits.length;k++){
                    int a=digits[i],b=digits[j],c=digits[k];
                    hs.add(a*100+b*10+c);
                    hs.add(a*100+c*10+b);
                    hs.add(b*100+a*10+c);
                    hs.add(b*100+c*10+a);
                    hs.add(c*100+b*10+a);
                    hs.add(c*100+a*10+b);
                }
            }
        }
        System.out.println(hs.size());
        Iterator<Integer> res=hs.iterator();
        int odd=0;
        while(res.hasNext()){
            int i=res.next();
            if(i%2!=0 || size(i)!=3){
                res.remove();
                odd++;
            }
        }
        int[] arr=new int [hs.size()];
        int j=0;
        for(Integer i:hs){
            arr[j++]=i;
        }
        Arrays.sort(arr);
        return arr;
    }
}