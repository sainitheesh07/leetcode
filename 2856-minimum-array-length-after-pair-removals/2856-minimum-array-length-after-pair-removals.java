class Solution {
    public int minLengthAfterRemovals(List<Integer> nums) {
        int n=nums.size();
        int j=(n+1)/2,i=0,totalLen=n;
        while(i<n/2 && j<n){
            if(nums.get(i)<nums.get(j)) totalLen-=2;
            i++;
            j++;
        }
        return totalLen;
    }
}