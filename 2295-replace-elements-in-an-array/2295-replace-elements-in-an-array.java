class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> h1=new HashMap<>();
        HashMap<Integer,Integer> h2=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            h1.put(i,nums[i]);
            h2.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            int old=operations[i][0],Knew=operations[i][1];
            if(h2.containsKey(old)){
                int index=h2.get(old);
                nums[index]=Knew;
                h1.put(index,Knew);
                h2.put(Knew,index);
                h1.remove(index,old);
                h2.remove(old,index);
            }
        }
        return nums;
    }
}