class Solution {
    public String evaluate(String s, List<List<String>> knowledge) {
        HashMap<String,String> hp=new HashMap<>();
        for(int i=0;i<knowledge.size();i++){
            hp.put(knowledge.get(i).get(0),knowledge.get(i).get(1));
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c=='('){
                int j=s.indexOf(")",i+1);
                sb.append(hp.getOrDefault(s.substring(i+1,j),"?"));
                i=j;
            }else{
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}