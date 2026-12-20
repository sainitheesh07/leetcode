class Solution {
    public long subArrayRanges(int[] nums) {
        long total=0;
        for(int i=0;i<nums.length;i++){
            int s=nums[i],l=nums[i];
            for(int j=i;j<nums.length;j++){
                s=Math.min(s,nums[j]);
                l=Math.max(l,nums[j]);
                total+=(l-s);
            }
        }
        return total;
    }
}