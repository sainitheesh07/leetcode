class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int min=Integer.MAX_VALUE;
        for(int i=l;i<=r;i++){
            int j=0,sum=0;
            for(int k=0;k<nums.size();k++){
                sum+=nums.get(k);
                if(k-j+1==i){
                    if(sum>0) min=Math.min(sum,min);
                    sum-=nums.get(j);
                    j++;
                }
            }
        }
        return min==Integer.MAX_VALUE?-1:min;
    }
}