class Solution {
    public int countElements(int[] nums) {
        int min=Integer.MAX_VALUE,max=Integer.MIN_VALUE;
        for(int i:nums){
            min=Math.min(min,i);
            max=Math.max(max,i);
        }
        int c=0;
        for(int i:nums) if(i==min||i==max) c++;
        return nums.length-c;
    }
}