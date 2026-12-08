class Solution {
    public int minimumAverageDifference(int[] nums) {
        int index=-1,n=nums.length;
        long[] a=new long [n];
        long[] b=new long [n+1];
        a[0]=nums[0];
        for(int i=1;i<n;i++){
            a[i]=a[i-1]+nums[i];
        }
        for(int i=n-1;i>=0;i--){
            b[i]=b[i+1]+nums[i];
        }
        long abs=0,min=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            long fv=a[i]/(i+1);
            long lv=(n-i-1==0)?0:b[i+1]/(n-i-1);
            abs=Math.abs(fv-lv);
            if(abs<min){
                min=abs;
                index=i;
            }
        }
        return index;
    }
}