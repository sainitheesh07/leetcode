class Solution {
    boolean validLine(String t,int n){
        String[] arr={"electronics","grocery","pharmacy","restaurant"};
        for(String i:arr){
            if(i.equals(t)) return true;
        }
        return false;
    }
    boolean validCode(String t,int n){
        if(t.equals("")) return false;
        for(char c:t.toCharArray()){
            if(!Character.isLetterOrDigit(c) && c!='_') return false;
        }
        return true;
    }
    public List<String> validateCoupons(String[] code, String[] businessLine, boolean[] isActive) {
        List<String> result=new ArrayList<>();
        List<String> e=new ArrayList<>();
        List<String> g=new ArrayList<>();
        List<String> p=new ArrayList<>();
        List<String> r=new ArrayList<>();
        int n=code.length;
        for(int i=0;i<n;i++){
            if(validCode(code[i],n) && validLine(businessLine[i],n) && isActive[i]){
                if(businessLine[i].startsWith("e")) e.add(code[i]);
                if(businessLine[i].startsWith("g")) g.add(code[i]);
                if(businessLine[i].startsWith("p")) p.add(code[i]);
                if(businessLine[i].startsWith("r")) r.add(code[i]);
            }
        }
        Collections.sort(e);
        Collections.sort(g);
        Collections.sort(p);
        Collections.sort(r);
        result.addAll(e);
        result.addAll(g);
        result.addAll(p);
        result.addAll(r);
        return result;
    }
}