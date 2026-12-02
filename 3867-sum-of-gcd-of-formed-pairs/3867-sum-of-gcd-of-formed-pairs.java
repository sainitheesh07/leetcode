class Solution {
    int gcd(int a,int b){
        while(b!=0){
            int t=a%b;
            a=b;
            b=t;
        }
        return a;
    }
    public long gcdSum(int[] nums) {
        int max=0;
        int[] pre=new int [nums.length];
        for(int i=0;i<nums.length;i++){
            max=Math.max(max,nums[i]);
            pre[i]=gcd(nums[i],max);
        }
        Arrays.sort(pre);
        int i=0,j=nums.length-1;
        long sum=0;
        while(i<j){
            if(i==j) return sum;
            sum+=gcd(pre[i],pre[j]);
            i++;
            j--;
        }
        return sum;
    }
}